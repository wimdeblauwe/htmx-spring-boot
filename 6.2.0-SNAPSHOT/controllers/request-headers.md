# Request headers

> Read the htmx request headers in a controller method or a template.

Source: https://wimdeblauwe.github.io/htmx-spring-boot/6.2.0-SNAPSHOT/controllers/request-headers/

To access the various [htmx request headers](https://four.htmx.org/reference/headers#request) in a controller method, you can use the class [`HtmxRequest`](https://javadoc.io/doc/io.github.wimdeblauwe/htmx-spring-boot/latest/io/github/wimdeblauwe/htmx/spring/boot/mvc/HtmxRequest.html)
as a controller method argument.

For example, a page can have a button that only refreshes the list:

```html
<button hx-get="/users" hx-target="#user-list">Refresh</button>
<div id="user-list"></div>
```

The controller method returns the list for that button, and the full page if the user opens `/users` in the browser,
clicks a boosted link or uses the back button:

```java
@GetMapping("/users")
public String users(HtmxRequest htmxRequest) {
    if (htmxRequest.isPartialRequest()) {
        return "users :: list";
    }
    return "users";
}
```

The argument is always there. For a request that was not made by htmx, `isHtmxRequest()` returns `false`.

## Methods

| Method | Header | What it returns |
|---|---|---|
| `isHtmxRequest()` | `HX-Request` | Whether htmx made the request |
| `isPartialRequest()` | `HX-Request-Type` | Whether the response is for a part of the page. It is `false` if htmx needs the full page: the target is the `body`, or the element uses `hx-select` |
| `isBoosted()` | `HX-Boosted` | Whether the request comes from a link or form with `hx-boost` |
| `isHistoryRestoreRequest()` | `HX-History-Restore-Request` | Whether htmx loads the page again for the back or forward button |
| `getCurrentUrl()` | `HX-Current-URL` | The URL that the browser shows |
| `getSource()` | `HX-Source` | The element that made the request, such as `button#save` |
| `getSourceElementName()` | `HX-Source` | Only the tag name, such as `button` |
| `getSourceElementId()` | `HX-Source` | Only the ID, such as `save` |
| `getTarget()` | `HX-Target` | The element that receives the response, such as `div#user-list` |
| `getTargetElementName()` | `HX-Target` | Only the tag name, such as `div` |
| `getTargetElementId()` | `HX-Target` | Only the ID, such as `user-list` |
| `getPromptResponse()` | `HX-Prompt` | The answer of the user, with the [hx-prompt](https://four.htmx.org/extensions/hx-prompt) extension |

The `get` methods return `null` if the header is missing or the element has no ID.

## In a view

The `HtmxRequest` object is also exposed as a model attribute named `htmxRequest`, so you can access it directly in your views, such as Thymeleaf templates:

```html
<div th:if="${htmxRequest.isHtmxRequest()}">It is an htmx Request</div>
```
