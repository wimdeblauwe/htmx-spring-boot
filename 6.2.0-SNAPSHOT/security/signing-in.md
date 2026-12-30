# Signing in with htmx

> Submit the login form with htmx, and follow Spring Security's redirects without a full page load.

Source: https://wimdeblauwe.github.io/htmx-spring-boot/6.2.0-SNAPSHOT/security/signing-in/

htmx provides a special way to send a redirect instruction to the client, keeping a success code ([200](https://developer.mozilla.org/en-US/docs/Web/HTTP/Status/200)) and sending a custom HTTP header from the server ([HX-Location](https://four.htmx.org/reference/headers/HX-Location) / [HX-Redirect](https://four.htmx.org/reference/headers/HX-Redirect)). Htmx correctly interprets these headers and follows the redirect, replacing the response in the page body.

You can take advantage of this behavior by integrating the `HxLocationRedirectAuthenticationFailureHandler`, `HxLocationRedirectAuthenticationSuccessHandler`, `HxLocationRedirectLogoutSuccessHandler`, `HxLocationRedirectAuthenticationEntryPoint` and/or `HxLocationRedirectAccessDeniedHandler` into the `SecurityFilterChain` bean definition.
For non-htmx requests, they redirect as usual.

For example, with this login form and logout button in Thymeleaf templates, where `hx:post` also adds the
[CSRF token](https://wimdeblauwe.github.io/htmx-spring-boot/6.2.0-SNAPSHOT/thymeleaf/csrf.md):

```html
<form hx:post="@{/login}">
    <input name="username">
    <input name="password" type="password">
    <button type="submit">Sign in</button>
</form>
```

```html
<button hx:post="@{/logout}">Sign out</button>
```

Configure the handlers like this:

```java
@Bean
public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    // probably some other configurations here
    return http
            .formLogin(login -> login
                    .failureHandler(new HxLocationRedirectAuthenticationFailureHandler("/login?failure"))
                    .successHandler(new HxLocationRedirectAuthenticationSuccessHandler("/home?login"))
            ).logout(logout -> logout
                    .logoutSuccessHandler(new HxLocationRedirectLogoutSuccessHandler("/home?logout"))
            ).exceptionHandling(handler -> handler
                    .authenticationEntryPoint(new HxLocationRedirectAuthenticationEntryPoint("/login?unauthorized"))
                    .accessDeniedHandler(new HxLocationRedirectAccessDeniedHandler("/error?forbidden"))
            ).build();
}
```

## Combine it with an expired session

`HxLocationRedirectAuthenticationEntryPoint` and `HxLocationRedirectAccessDeniedHandler` take the place of
[the classes for an expired session](https://wimdeblauwe.github.io/htmx-spring-boot/6.2.0-SNAPSHOT/security/expired-session.md): there is one entry point and one access denied
handler. To sign in with htmx and handle an expired session, combine the login, logout and failure handlers with those
instead:

```java
@Bean
public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    // probably some other configurations here
    return http
            .formLogin(login -> login
                    .loginPage("/login")
                    .permitAll()
                    .failureHandler(new HxLocationRedirectAuthenticationFailureHandler("/login?failure"))
                    .successHandler(new HxLocationRedirectAuthenticationSuccessHandler("/home?login"))
            ).logout(logout -> logout
                    .logoutSuccessHandler(new HxLocationRedirectLogoutSuccessHandler("/home?logout"))
            ).exceptionHandling(exceptions -> exceptions
                    .authenticationEntryPoint(new HxRedirectToPageAuthenticationEntryPoint(
                            new LoginUrlAuthenticationEntryPoint("/login")))
                    .accessDeniedHandler(new HxRedirectToPageAccessDeniedHandler())
            ).build();
}
```

The success handler sends the user back to the request Spring Security saved, which is then the page, and to
`/home?login` when nothing was saved.

## Boosted redirects

You can use the provided `HxLocationBoostedRedirectStrategy` as the second parameter in the handlers, instructing the client to include the [HX-Boosted](https://four.htmx.org/reference/headers/HX-Boosted) header in the new request. This can be useful if you want to take advantage of existing controller optimizations, for example, rendering a fragment instead of the full page for non-boosted, htmx-driven requests:

```java
@GetMapping("/login")
String login(HtmxRequest request) {
    return request.isHtmxRequest() && !request.isBoosted()
            ? "pages/login :: content"
            : "pages/login";
}
```
