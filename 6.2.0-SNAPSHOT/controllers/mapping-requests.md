# Mapping requests

> Call a controller method only for requests that are made by htmx.

Source: https://wimdeblauwe.github.io/htmx-spring-boot/6.2.0-SNAPSHOT/controllers/mapping-requests/

Controller methods can be annotated with
[`@HxRequest`](https://javadoc.io/doc/io.github.wimdeblauwe/htmx-spring-boot/latest/io/github/wimdeblauwe/htmx/spring/boot/mvc/HxRequest.html)
to be selected only if it is a htmx-based request.

This button makes htmx send a request to `/users`:

```html
<button hx-get="/users">Load users</button>
```

The following method is called for that request, but not if the user opens `/users` in the browser:

```java
@HxRequest
@GetMapping("/users")
public String users() {
    return "view";
}
```
> **Tip**
>
> This annotation allows composition if you want to combine them.
> For example, you can combine annotations to create a custom `@HxGetMapping`.

## By triggering element

If you want to restrict the invocation of a controller method to a specific triggering element, set the `value` of
`@HxRequest`, or `source` if you want to be explicit. It is compared with the
[HX-Source](https://four.htmx.org/reference/headers/HX-Source) header, which has the format `tag#id`, or only the tag
name for an element without an ID.

For this button, the header is `button#my-element`:

```html
<button id="my-element" hx-get="/users">Load users</button>
```

So this method is called for that button only:

```java
@HxRequest("button#my-element")
@GetMapping("/users")
public String users() {
    return "view";
}
```

## By target element

If you want to restrict the invocation of a controller method to a specific target element, set `target`. It is compared
with the [HX-Target](https://four.htmx.org/reference/headers/HX-Target) header, which has the same format.

For this button, the header is `div#my-target`:

```html
<button hx-get="/users" hx-target="#my-target">Load users</button>
<div id="my-target"></div>
```

So this method is called for every element that puts the response in that `div`:

```java
@HxRequest(target = "div#my-target")
@GetMapping("/users")
public String users() {
    return "view";
}
```

## Boosted and history restore requests

- Boosted requests (`hx-boost`) are included. Use `@HxRequest(boosted = false)` to exclude them.
- Requests for history restoration are not included, because they need the full page. Use
  `@HxRequest(historyRestoreRequest = true)` to include them.
