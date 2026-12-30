# Markup selectors

> Return only parts of a Thymeleaf template, alone or as several HTML fragments.

Source: https://wimdeblauwe.github.io/htmx-spring-boot/6.2.0-SNAPSHOT/thymeleaf/markup-selectors/

The Thymeleaf integration for Spring supports the specification of a [Markup Selector](https://www.thymeleaf.org/doc/tutorials/3.0/usingthymeleaf.html#appendix-c-markup-selector-syntax)
for views. The Markup Selector will be used for selecting the section
of the template that should be processed, discarding the rest of the template.
This is quite handy when it comes to htmx and for example [Out Of Band Swaps](https://four.htmx.org/docs#out-of-band-swaps),
where you only have to return parts of your template.

For example, the template `users` has a fragment `list` and a fragment `count`:

```html
<span id="user-count" th:fragment="count" hx-swap-oob="true" th:text="${count}"></span>

<button hx:get="@{/users}" hx-target="#user-list" hx-swap="outerHTML">Refresh</button>
<ul id="user-list" th:fragment="list">
    <li th:each="user : ${users}" th:text="${user.name}"></li>
</ul>
```

The following method is called for the button. It combines the two fragments via `FragmentsRendering`, each with its own
Markup Selector:

```java
@HxRequest
@GetMapping("/users")
public View users(Model model) {
    model.addAttribute("users", userRepository.findAll());
    model.addAttribute("count", userRepository.count());

    return FragmentsRendering
            .with("users :: list")
            .fragment("users :: count")
            .build();
}
```

This is also possible using `Collection<ModelAndView>` as return type:

```java
@HxRequest
@GetMapping("/users")
public Collection<ModelAndView> users() {
    return List.of(
            new ModelAndView("users :: list", Map.of("users", userRepository.findAll())),
            new ModelAndView("users :: count", Map.of("count", userRepository.count()))
    );
}
```

See [HTML fragments](https://wimdeblauwe.github.io/htmx-spring-boot/6.2.0-SNAPSHOT/controllers/html-fragments.md) for more about returning several fragments.
