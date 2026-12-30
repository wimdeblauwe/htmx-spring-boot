# Dialect

> Use Thymeleaf expressions in htmx attributes, inline maps in hx:vals, and your own attributes.

Source: https://wimdeblauwe.github.io/htmx-spring-boot/6.2.0-SNAPSHOT/thymeleaf/dialect/

The Thymeleaf dialect of `htmx-spring-boot-thymeleaf` has appropriate processors that enable Thymeleaf to perform
calculations and expressions in htmx-related attributes.

See [Attribute Reference](https://four.htmx.org/reference/attributes) for the related htmx documentation.

> **Note**
>
> The `:` colon instead of the typical hyphen.
>
> - `hx:get`: This is a Thymeleaf processing enabled attribute
> - `hx-get`: This is just a static attribute if you don't need the Thymeleaf processing

For example, this Thymeleaf template:

```html
<div hx:get="@{/users/{id}(id=${userId})}" hx-target="#otherElement">Load user details</div>
```

Will be rendered as:

```html
<div hx-get="/users/123" hx-target="#otherElement">Load user details</div>
```

> **Caution**
>
> Be careful about using `#` in the value. If you do `hx:target="#mydiv"`, then this will not work as Thymeleaf uses
> the `#` symbol for translation keys. Either use `hx-target="#mydiv"` or `hx:target="${'#mydiv'}"`.

## Maps in hx:vals

The [hx-vals](https://four.htmx.org/reference/attributes/hx-vals) attribute allows to add to the parameters that will be submitted
with the AJAX request. The value of the attribute should be a JSON string.

The library makes it a bit easier to write such a JSON string by adding support for inline maps.

For example, this Thymeleaf expression:

```html
<div hx:vals="${ {id: user.id } }"></div>
```

will render as follows, if `user.id` has the value `1234`:

```html
<div hx-vals="{&quot;id&quot;:1234}"></div>
```

You can use multiple values like this:

```html
<div hx:vals="${ {id: user.id, groupId: group.id } }"></div>
```

Entries with a `null` value are left out.

## Custom attributes

The Thymeleaf dialect has corresponding processors for most of the core `hx-*` attributes, as well as for those from the [official extensions](https://four.htmx.org/extensions).
However, if you need an attribute that is not supported out of the box (e.g. from a custom extension), you can register it by customizing the dialect through an `HtmxDialectCustomizer` bean:

```java
@Bean
HtmxDialectCustomizer htmxDialectCustomizer() {
    return dialect -> dialect
            .registerCustomAttribute("my-attribute")
            .registerCustomCsrfAttribute("my-csrf-attribute")
            .registerCustomCsrfAttribute("my-csrf-on-post-attribute", value -> value.equals("post"));
}
```

- The first registers `my-attribute` as a custom attribute. You can use `hx:my-attribute="${someValue}"` in the Thymeleaf template, and it is rendered as `hx-my-attribute`.
- The second registers `my-csrf-attribute` as a CSRF-aware attribute. You can use `hx:my-csrf-attribute="${someValue}"` in the Thymeleaf template, and the [CSRF token](https://wimdeblauwe.github.io/htmx-spring-boot/6.2.0-SNAPSHOT/thymeleaf/csrf.md) is automatically rendered into the `hx-headers` attribute of the HTML element.
- The third registers `my-csrf-on-post-attribute` as a conditional CSRF-aware attribute. You can use `hx:my-csrf-on-post-attribute="${someValue}"` in the Thymeleaf template, and the CSRF token is automatically rendered into the `hx-headers` attribute of the HTML element, but only if the value of the attribute is `post`.
