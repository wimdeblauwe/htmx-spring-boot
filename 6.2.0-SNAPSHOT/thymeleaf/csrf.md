# CSRF tokens

> The dialect adds the CSRF token of Spring Security to htmx requests that need it.

Source: https://wimdeblauwe.github.io/htmx-spring-boot/6.2.0-SNAPSHOT/thymeleaf/csrf/

A Cross-Site Request Forgery (CSRF) attack tricks an authenticated user into performing unintended state-changing actions in a web application.

By default, Spring Security provides built-in protection against CSRF attacks on unsafe HTTP methods, while Thymeleaf automatically includes the required CSRF token as a hidden field in forms using `th:action`.

The library extends this support to htmx by automatically injecting the CSRF token into the request headers through the `hx-headers` attribute of elements using `hx:post`, `hx:put`, `hx:patch`, or `hx:delete`, even if the element is not part of a form.

For example, this Thymeleaf template:

```html
<a hx:post="@{/logout}">Log out</a>
```

Will be rendered as:

```html
<a hx-post="/logout" hx-headers="{&quot;X-CSRF-TOKEN&quot;:&quot;abc123&quot;}">Log out</a>
```

Values that are already in `hx-headers` are kept.

> **Note**
>
> Use the attributes with a colon. The library does not see a static attribute such as `hx-post`, so it gets no token.

You can do the same for [your own attributes](https://wimdeblauwe.github.io/htmx-spring-boot/6.2.0-SNAPSHOT/thymeleaf/dialect.md#custom-attributes).

## Requests without these attributes

For static attributes, or requests from your own JavaScript with `htmx.ajax()`, add the token to every htmx request
instead. Put it in the `<head>` of the page:

```html
<meta name="_csrf" th:content="${_csrf.token}">
<meta name="_csrf_header" th:content="${_csrf.headerName}">
```

And add it to the headers when htmx prepares a request:

```js
document.addEventListener('htmx:config:request', event => {
    const token = document.querySelector('meta[name="_csrf"]').content;
    const headerName = document.querySelector('meta[name="_csrf_header"]').content;
    event.detail.ctx.request.headers[headerName] = token;
});
```

This also works with `htmx-spring-boot` and another template engine, if you write the `<meta>` tags in its syntax.
