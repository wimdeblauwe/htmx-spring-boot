# HTML fragments

> Return several HTML fragments in one response, for out of band swaps.

Source: https://wimdeblauwe.github.io/htmx-spring-boot/6.2.0-SNAPSHOT/controllers/html-fragments/

In Spring MVC, view rendering typically involves specifying one view and one model. However, in htmx a common capability is to send multiple HTML fragments that
htmx can use to update different parts of the page, which is called [Out Of Band Swaps](https://four.htmx.org/docs#out-of-band-swaps). Spring offers the ability to return
multiple HTML fragments using `Collection<ModelAndView>` or `FragmentsRendering` as return type of controller methods. Further information on this can be found in the
Spring Framework documentation under [HTML Fragments](https://docs.spring.io/spring-framework/reference/web/webmvc-view/mvc-fragments.html).

For example, this button updates the list, but the number of users is somewhere else on the page:

```html
<span id="user-count"></span>

<button hx-get="/users" hx-target="#user-list">Refresh</button>
<div id="user-list"></div>
```

So the response needs both. The list goes to the target of the button, and `hx-swap-oob` makes htmx replace the element
with the same `id`:

```html
<!-- users/list -->
<ul>
    <li>Ada</li>
    <li>Grace</li>
</ul>

<!-- users/count -->
<span id="user-count" hx-swap-oob="true">2</span>
```

Example with `FragmentsRendering`:

```java
@HxRequest
@GetMapping("/users")
public View users(Model model) {
    model.addAttribute("users", userRepository.findAll());
    model.addAttribute("count", userRepository.count());

    return FragmentsRendering
            .with("users/list")
            .fragment("users/count")
            .build();
}
```

Example with `Collection<ModelAndView>`:

```java
@HxRequest
@GetMapping("/users")
public Collection<ModelAndView> users() {
    return List.of(
            new ModelAndView("users/list", Map.of("users", userRepository.findAll())),
            new ModelAndView("users/count", Map.of("count", userRepository.count()))
    );
}
```

With Thymeleaf, the fragments can come from a single template: see [Markup selectors](https://wimdeblauwe.github.io/htmx-spring-boot/6.2.0-SNAPSHOT/thymeleaf/markup-selectors.md).

## Return nothing

To remove an element from the page, replace it with an empty response:

```html
<li>
    Ada
    <button hx-delete="/users/123" hx-target="closest li" hx-swap="outerHTML">Delete</button>
</li>
```

Use `@ResponseBody`, so Spring does not look for a view. The annotations for the
[response headers](https://wimdeblauwe.github.io/htmx-spring-boot/6.2.0-SNAPSHOT/controllers/response-headers.md#annotations) work here too:

```java
@HxRequest
@HxTrigger("userDeleted")
@DeleteMapping("/users/{id}")
@ResponseBody
public String delete(@PathVariable Long id) {
    userRepository.deleteById(id);
    return "";
}
```

> **Caution**
>
> Don't use the status _204 No Content_ for this. htmx does not swap a 204, so the element stays on the page.
