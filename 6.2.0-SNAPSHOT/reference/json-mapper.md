# JSON mapper

> Customize how JSON values are written to htmx response headers.

Source: https://wimdeblauwe.github.io/htmx-spring-boot/6.2.0-SNAPSHOT/reference/json-mapper/

The `JsonMapper` used to serialize JSON values written to htmx response headers (e.g. `HX-Trigger`)
can be customized by overriding the bean named `htmxJsonMapper`:

```java
@Bean(defaultCandidate = false)
JsonMapper htmxJsonMapper() {
    return JsonMapper.builder()
                     // header values must be ASCII, so keep escaping non-ASCII characters
                     .enable(JsonWriteFeature.ESCAPE_NON_ASCII)
                     // your customizations
                     .build();
}
```

With `defaultCandidate = false`, Spring Boot still creates its own `JsonMapper` for the rest of your application.
