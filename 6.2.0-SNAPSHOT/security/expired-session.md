# After the session expired

> Send the user to the login page when an htmx request is made after the session expired.

Source: https://wimdeblauwe.github.io/htmx-spring-boot/6.2.0-SNAPSHOT/security/expired-session/

When the session has expired, an htmx request gets Spring Security's normal answer, which htmx cannot follow:
a GET is redirected to the login page, which htmx swaps into the request's target, and a POST (or PUT, PATCH,
DELETE) fails its CSRF check with a 403, and htmx swaps that error response into the target too.
On top of that, the htmx request's URL is saved as the request to return to after signing in, and it may be a fragment
endpoint.

## Redirect to the page

`HxRedirectToPageAuthenticationEntryPoint` and `HxRedirectToPageAccessDeniedHandler` answer such htmx requests with
`HX-Redirect` to the page the request was made from (`HX-Current-URL`, or the link itself for a boosted link).
The browser loads that page as a normal navigation, so your own entry point takes over (a login form, an OAuth2
provider) and the page is what the user returns to after signing in.

Give the entry point the one your application uses for every other request, such as the login form's:

```java
@Bean
public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    // probably some other configurations here
    http.formLogin(login -> login.loginPage("/login").permitAll())
        .exceptionHandling(exceptions -> exceptions
                .authenticationEntryPoint(new HxRedirectToPageAuthenticationEntryPoint(
                        new LoginUrlAuthenticationEntryPoint("/login")))
                .accessDeniedHandler(new HxRedirectToPageAccessDeniedHandler()));
    return http.build();
}
```

With OAuth2 login, that is `new LoginUrlAuthenticationEntryPoint("/oauth2/authorization/<registration id>")`.

- Requests that are no htmx requests go to the entry point you pass, so they behave as before. If you have an access
  denied handler of your own, pass it to `HxRedirectToPageAccessDeniedHandler` as its delegate.
- The entry point removes the htmx request from the `RequestCache`. Pass your own cache to its constructor if it is
  not an `HttpSessionRequestCache`.
- The access denied handler only answers a missing CSRF token (the session that held it is gone). Every other denial,
  such as a signed-in user without the required role, goes to its delegate (`AccessDeniedHandlerImpl` by default).
- Only the path and query of `HX-Current-URL` are used, so the redirect stays on your application's origin. Without a
  usable page, `HX-Refresh` reloads the current one.
- Why not `defaultAuthenticationEntryPointFor(entryPoint, new RequestHeaderRequestMatcher("HX-Request"))`? Spring
  Security makes the first entry point registered that way the default for requests no other entry point claims, and
  that registration runs before the login form's. Requests that are no htmx requests and do not ask for HTML (a
  `fetch` without an `Accept` header, `curl`, a MockMvc test without `accept(...)`) would then get a plain 401 (the
  entry point's no-argument constructor) instead of the redirect to the login page.

## Refresh the page

The older `HxRefreshHeaderAuthenticationEntryPoint` is a simpler alternative for the entry point: it answers with a
403 and `HX-Refresh`, so htmx reloads the current page. It leaves the htmx request saved as the request to return to,
a boosted link reloads the page the user was on rather than the one they clicked, and it does not cover a POST whose
CSRF token expired with the session.
See the [htmx-authentication-error-handling](https://www.wimdeblauwe.com/blog/2022/10/04/htmx-authentication-error-handling/)
blog post for the background.

```java
var htmxRequest = new RequestHeaderRequestMatcher("HX-Request");
http.exceptionHandling(exceptions -> exceptions
        .defaultAuthenticationEntryPointFor(new HxRefreshHeaderAuthenticationEntryPoint(), htmxRequest));
```
