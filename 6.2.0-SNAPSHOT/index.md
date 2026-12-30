# Introduction

> Spring Boot and Thymeleaf library for htmx 4.x and later.

Source: https://wimdeblauwe.github.io/htmx-spring-boot/6.2.0-SNAPSHOT/

The project simplifies the integration of [htmx](https://four.htmx.org/) with [Spring Boot](https://spring.io/projects/spring-boot) / [Spring Web MVC](https://docs.spring.io/spring-framework/reference/web/webmvc.html) applications.
It provides a set of views, annotations, and argument resolvers for controllers to easily handle htmx-related request and response headers.
This ensures seamless interaction between the frontend and backend, especially for dynamic content updates via htmx.

Additionally, the project includes a custom [Thymeleaf](https://www.thymeleaf.org/) dialect to enable smooth rendering of htmx-specific attributes within Thymeleaf templates.
With these tools, developers can quickly implement htmx-driven interactions, such as AJAX-based partial page updates, with minimal configuration.

> **Note**
>
> For htmx 2.x support, please refer to the [5.x branch](https://github.com/wimdeblauwe/htmx-spring-boot/tree/5.x).

[Getting started](https://wimdeblauwe.github.io/htmx-spring-boot/6.2.0-SNAPSHOT/getting-started.md) shows how to add it to your project.

## What you can do with it

- [Map requests](https://wimdeblauwe.github.io/htmx-spring-boot/6.2.0-SNAPSHOT/controllers/mapping-requests.md) that are made by htmx to their own controller methods.
- Read the [htmx request headers](https://wimdeblauwe.github.io/htmx-spring-boot/6.2.0-SNAPSHOT/controllers/request-headers.md) in a controller method or a template.
- Set the [htmx response headers](https://wimdeblauwe.github.io/htmx-spring-boot/6.2.0-SNAPSHOT/controllers/response-headers.md) with a method argument, a view or an annotation.
- Return several [HTML fragments](https://wimdeblauwe.github.io/htmx-spring-boot/6.2.0-SNAPSHOT/controllers/html-fragments.md) in one response.
- Handle an [expired session](https://wimdeblauwe.github.io/htmx-spring-boot/6.2.0-SNAPSHOT/security/expired-session.md) and [sign in with htmx](https://wimdeblauwe.github.io/htmx-spring-boot/6.2.0-SNAPSHOT/security/signing-in.md) when you use Spring Security.
- Use Thymeleaf expressions in [htmx attributes](https://wimdeblauwe.github.io/htmx-spring-boot/6.2.0-SNAPSHOT/thymeleaf/dialect.md), with [automatic CSRF tokens](https://wimdeblauwe.github.io/htmx-spring-boot/6.2.0-SNAPSHOT/thymeleaf/csrf.md).

## Articles

Links to articles and blog posts about this library:

- [Redirect attributes with Spring MVC and htmx](https://www.wimdeblauwe.com/blog/2024/11/19/redirect-attributes-with-spring-mvc-and-htmx/)
- [Release 1.0.0 and 2.0.0 of htmx-spring-boot-thymeleaf](https://www.wimdeblauwe.com/blog/2022/12/11/release-1.0.0-and-2.0.0-of-htmx-spring-boot-thymeleaf/)
- [Htmx authentication error handling](https://www.wimdeblauwe.com/blog/2022/10/04/htmx-authentication-error-handling/)
- [Thymeleaf and htmx with out of band swaps](https://www.wimdeblauwe.com/blog/2022/06/15/thymeleaf-and-htmx-with-out-of-band-swaps/)

## Support

If you have problems with the library, or you are missing a feature, feel free to create an
[issue on GitHub](https://github.com/wimdeblauwe/htmx-spring-boot/issues).
