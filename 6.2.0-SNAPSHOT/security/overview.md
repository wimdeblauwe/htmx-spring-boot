# Overview

> Choose how Spring Security answers htmx requests.

Source: https://wimdeblauwe.github.io/htmx-spring-boot/6.2.0-SNAPSHOT/security/overview/

Spring Security answers requests with redirects and error pages that are meant for the browser, not for htmx.
The library has classes for two situations:

- **An htmx request after the session expired.** Without help, the login page is swapped into the request's target,
  or a POST fails its CSRF check and the error response is swapped into it. See
  [After the session expired](https://wimdeblauwe.github.io/htmx-spring-boot/6.2.0-SNAPSHOT/security/expired-session.md).
- **A login form that is itself submitted with htmx.** Without help, htmx swaps the page Spring Security redirects to
  after signing in, signing out or a failed attempt into the form's target. See [Signing in with htmx](https://wimdeblauwe.github.io/htmx-spring-boot/6.2.0-SNAPSHOT/security/signing-in.md).

Spring Security has one authentication entry point and one access denied handler per filter chain, so pick one of the
approaches below for those two. The login, logout and failure handlers of [Signing in with htmx](https://wimdeblauwe.github.io/htmx-spring-boot/6.2.0-SNAPSHOT/security/signing-in.md)
can be combined with any of them.

| Entry point | What an htmx request gets when authentication is needed |
|---|---|
| `HxRedirectToPageAuthenticationEntryPoint` | `HX-Redirect` to the page: a normal navigation to it, after which your own entry point asks the user to sign in (recommended) |
| `HxRefreshHeaderAuthenticationEntryPoint` | `HX-Refresh`: the current page is reloaded |
| `HxLocationRedirectAuthenticationEntryPoint` | `HX-Location` to a fixed URL: htmx loads that page with an ajax request and swaps it into the `body` |

To send the CSRF token with htmx requests, see [CSRF tokens](https://wimdeblauwe.github.io/htmx-spring-boot/6.2.0-SNAPSHOT/thymeleaf/csrf.md).
