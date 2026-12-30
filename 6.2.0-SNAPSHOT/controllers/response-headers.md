# Response headers

> Set the htmx response headers with HtmxResponse, special views or annotations.

Source: https://wimdeblauwe.github.io/htmx-spring-boot/6.2.0-SNAPSHOT/controllers/response-headers/

There are two ways to set [htmx response headers](https://four.htmx.org/reference/headers#response) in controller methods:

- Use [`HtmxResponse`](https://javadoc.io/doc/io.github.wimdeblauwe/htmx-spring-boot/latest/io/github/wimdeblauwe/htmx/spring/boot/mvc/HtmxResponse.html)
  as controller method argument, in combination with different views as return value. This is more flexible and allows
  you to dynamically set the response headers based on the request.
- Use [annotations](#annotations), e.g. `@HxTrigger`.

## HtmxResponse and views

Most of the headers can be set by using `HtmxResponse` as controller method argument, except for some control flow
response headers such as [HX-Redirect](https://four.htmx.org/reference/headers/HX-Redirect). For these response headers,
you have to use a corresponding view as return value of the controller method:

- [`HtmxRedirectView`](https://javadoc.io/doc/io.github.wimdeblauwe/htmx-spring-boot/latest/io/github/wimdeblauwe/htmx/spring/boot/mvc/HtmxRedirectView.html) - sets the [HX-Redirect](https://four.htmx.org/reference/headers/HX-Redirect) header to do a client-side redirect.
- [`HtmxLocationRedirectView`](https://javadoc.io/doc/io.github.wimdeblauwe/htmx-spring-boot/latest/io/github/wimdeblauwe/htmx/spring/boot/mvc/HtmxLocationRedirectView.html) - sets the [HX-Location](https://four.htmx.org/reference/headers/HX-Location) header to do a client-side redirect without reloading the whole page.
- [`HtmxRefreshView`](https://javadoc.io/doc/io.github.wimdeblauwe/htmx-spring-boot/latest/io/github/wimdeblauwe/htmx/spring/boot/mvc/HtmxRefreshView.html) - sets the [HX-Refresh](https://four.htmx.org/reference/headers/HX-Refresh) header to do a client-side refresh of the current page.

By default, `HtmxLocationRedirectView` puts the new page in the `body`. Use `setTarget`, `setSwap` and `setSelect` to put
it, or a part of it, somewhere else, and `setHeaders` to add headers to the request for that page.

### Special view names

For these views, there is also a special view name handling if you prefer to return a view name instead of a view instance:

- Redirect URLs can be specified via `redirect:htmx:`, e.g. `redirect:htmx:/path`, which causes htmx to perform a redirect to the specified URL.
- Location redirect URLs can be specified via `redirect:htmx:location:`, e.g. `redirect:htmx:location:/path`, which causes htmx to perform a client-side redirect without reloading the entire page.
- A refresh of the current page can be specified using `refresh:htmx`.

For example, this form is submitted with htmx:

```html
<form hx-post="/user/123" hx-swap="outerHTML">
    <input name="name">
    <button type="submit">Save</button>
</form>
```

If there are validation errors, the response replaces the form. Otherwise, htmx redirects to the list of users:

```java
@HxRequest
@PostMapping("/user/{id}")
public String user(@PathVariable Long id, @ModelAttribute @Valid UserForm form,
                   BindingResult bindingResult, RedirectAttributes redirectAttributes,
                   HtmxResponse htmxResponse) {

    if (bindingResult.hasErrors()) {
        return "user/form";
    }

    // update user ...
    redirectAttributes.addFlashAttribute("successMessage", "User has been successfully updated.");
    htmxResponse.addTrigger("user-updated");

    return "redirect:htmx:/user/list";
}
```

## Annotations

Use an annotation on a controller method if the value of the header is always the same. Each annotation has a matching
method on `HtmxResponse`, for a value that depends on the request:

| Header | Annotation | `HtmxResponse` | What it does |
|---|---|---|---|
| [HX-Trigger](#hx-trigger) | `@HxTrigger` | `addTrigger` | Triggers events in the browser |
| [HX-Push-Url](#hx-push-url) | `@HxPushUrl` | `setPushUrl` | Adds a URL to the browser history |
| [HX-Replace-Url](#hx-replace-url) | `@HxReplaceUrl` | `setReplaceUrl` | Replaces the current URL |
| [HX-Retarget](#hx-retarget) | `@HxRetarget` | `setRetarget` | Puts the response in another element |
| [HX-Reselect](#hx-reselect) | `@HxReselect` | `setReselect` | Uses only a part of the response |
| [HX-Reswap](#hx-reswap) | `@HxReswap` | `setReswap` | Changes how the response is put on the page |

The last three override the `hx-target`, `hx-select` and `hx-swap` attributes of the element that made the request.

### HX-Trigger

The [HX-Trigger](https://four.htmx.org/reference/headers/HX-Trigger) header makes htmx trigger one or more events after
the response is swapped into the page. This is how a response can update other parts of the page:

```java
@HxRequest
@HxTrigger("userUpdated") // the event 'userUpdated' will be triggered by htmx
@GetMapping("/users")
public String users() {
    return "view";
}
```

The event is triggered on the element that made the request, and bubbles up from there. So another element can listen to
it with `from:body`. This one then updates itself:

```html
<div hx-get="/users/count" hx-trigger="userUpdated from:body"></div>
```

For several events, use `@HxTrigger({"userUpdated", "countChanged"})`, or call `addTrigger` several times.

An event can also have details, which the annotation does not support. They are written as JSON, with the
[JSON mapper](https://wimdeblauwe.github.io/htmx-spring-boot/6.2.0-SNAPSHOT/reference/json-mapper.md) of the library:

```java
htmxResponse.addTrigger("userUpdated", Map.of("id", 123, "name", "Ada"));
```

JavaScript finds them in `event.detail`:

```js
document.body.addEventListener('userUpdated', event => {
    console.log(event.detail.name);
});
```

### HX-Push-Url

The [HX-Push-Url](https://four.htmx.org/reference/headers/HX-Push-Url) header adds a new entry to the browser history and
shows its URL in the address bar. The user can go back to the previous URL with the back button.

| Annotation | Result |
|---|---|
| `@HxPushUrl` | Pushes the URL of the request, including the query string |
| `@HxPushUrl("/users/123")` | Pushes that URL |
| `@HxPushUrl(HtmxValue.FALSE)` | Pushes nothing, also if the element has `hx-push-url` or is boosted |

A URL that starts with a slash is relative to the context path of your application. Use `contextRelative = false` if you
don't want that.

With `HtmxResponse`, use `setPushUrl("/users/123")`, or `preventHistoryUpdate()` to push nothing. There,
`setContextRelative(false)` turns off the context path for `setPushUrl` and `setReplaceUrl`.

### HX-Replace-Url

The [HX-Replace-Url](https://four.htmx.org/reference/headers/HX-Replace-Url) header changes the URL in the address bar
without a new entry in the browser history. The back button then skips the old URL. This is useful for the filters of a
list, for example.

`@HxReplaceUrl` has the same options as `@HxPushUrl`: no value for the URL of the request, a URL, or `HtmxValue.FALSE`.
The URL must have the same origin as the current page.

A response can push or replace a URL, not both. With `HtmxResponse`, the last call of `setPushUrl` or `setReplaceUrl`
counts.

### HX-Retarget

The [HX-Retarget](https://four.htmx.org/reference/headers/HX-Retarget) header puts the response in another element than
the element was going to use. The value is a CSS selector:

```java
@HxRetarget("#error-message")
```

See [Exceptions](https://wimdeblauwe.github.io/htmx-spring-boot/6.2.0-SNAPSHOT/controllers/exceptions.md) for an example.

### HX-Reselect

The [HX-Reselect](https://four.htmx.org/reference/headers/HX-Reselect) header selects the part of the response that htmx
puts on the page. The value is a CSS selector for the HTML of the response. With this annotation, the method can return a
full page, while htmx only uses the list:

```java
@HxReselect("#user-list")
```

### HX-Reswap

The [HX-Reswap](https://four.htmx.org/reference/headers/HX-Reswap) header changes how htmx puts the response on the page.
This example adds the response after the last child of the target, and then scrolls to the bottom of the target:

```java
@HxReswap(value = HxSwapType.APPEND, scroll = HxReswap.Position.BOTTOM)
```

With `HtmxResponse`:

```java
htmxResponse.setReswap(HtmxReswap.append().scroll(HtmxReswap.Position.BOTTOM));
```

These are the values of `HxSwapType`. `HtmxReswap` has a method for each of them, such as `outerHtml()`:

| Value | What htmx does with the response |
|---|---|
| `DEFAULT` | Uses the default of htmx, which is `INNER_HTML` unless you changed `htmx.config.defaultSwap` |
| `INNER_HTML` | Replaces the content of the target |
| `OUTER_HTML` | Replaces the target itself |
| `TEXT_CONTENT` | Replaces the content of the target with the response as text, not as HTML |
| `BEFORE` | Inserts it before the target |
| `PREPEND` | Inserts it before the first child of the target |
| `APPEND` | Inserts it after the last child of the target |
| `AFTER` | Inserts it after the target |
| `INNER_MORPH` | Changes the content of the target to match the response, and keeps state and focus |
| `OUTER_MORPH` | Changes the target itself to match the response, and keeps state and focus |
| `OUTER_SYNC` | Updates the attributes of the target and replaces its children. The target stays on the page |
| `UPSERT` | Updates existing elements by ID and inserts new ones. Needs the [hx-upsert](https://four.htmx.org/extensions/hx-upsert) extension |
| `DELETE` | Removes the target, and ignores the response |
| `NONE` | Nothing. Out of band swaps still work |

`BEFORE_BEGIN`, `AFTER_BEGIN`, `BEFORE_END` and `AFTER_END` are the old names of `BEFORE`, `PREPEND`, `APPEND` and
`AFTER`, and are deprecated.

You can combine the value with these options. `HtmxReswap` has methods with the same names:

| Option | What it does |
|---|---|
| `swap` | The time to wait before the swap, in milliseconds (a `Duration` for `HtmxReswap`) |
| `settle` | The time to wait between the swap and the settle phase, in milliseconds (a `Duration` for `HtmxReswap`) |
| `transition` | Uses the [View Transitions API](https://developer.mozilla.org/en-US/docs/Web/API/View_Transitions_API) for the swap |
| `scroll` | Scrolls the target to its `TOP` or `BOTTOM` |
| `scrollTarget` | A CSS selector for another element to use for `scroll` |
| `show` | Scrolls the page until the `TOP` or `BOTTOM` of the target is visible. `NONE` turns this off for boosted links and forms, which use `TOP` |
| `showTarget` | A CSS selector for another element to use for `show` |
| `focusScroll` | Whether the page scrolls to the element that has the focus after the swap |
| `target` | A CSS selector for another target, like [HX-Retarget](#hx-retarget) |
| `strip` | Removes the outer element of the response, and only uses its content |
| `ignoreTitle` | Doesn't change the title of the page, also if the response has a `<title>` |
| `swapEmpty` | Also does the swap if the response has no content left for the target, for example because it only has out of band swaps. The target is then emptied |
