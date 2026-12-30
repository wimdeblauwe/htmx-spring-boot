# Exceptions

> Use the htmx request and response headers in exception handlers.

Source: https://wimdeblauwe.github.io/htmx-spring-boot/6.2.0-SNAPSHOT/controllers/exceptions/

It is also possible to use `HtmxRequest` and `HtmxResponse` as method argument in handler methods annotated with `@ExceptionHandler`.

For example, this button puts the users in `#user-list`, but an error has to go to `#error-message`:

```html
<div id="error-message"></div>

<button hx-get="/users" hx-target="#user-list">Load users</button>
<div id="user-list"></div>
```

The exception handler changes the target of the response:

```java
@ExceptionHandler(Exception.class)
public String handleError(Exception ex, HtmxRequest htmxRequest, HtmxResponse htmxResponse) {
    if (htmxRequest.isHtmxRequest()) {
        htmxResponse.setRetarget("#error-message");
    }
    return "error";
}
```

You can also add annotations on an exception handler to set [response headers](https://wimdeblauwe.github.io/htmx-spring-boot/6.2.0-SNAPSHOT/controllers/response-headers.md#annotations):

```java
@ExceptionHandler(Exception.class)
@HxRetarget("#error-message")
public String handleError(Exception ex) {
    return "error";
}
```
