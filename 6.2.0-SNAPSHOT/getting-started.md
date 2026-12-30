# Getting started

> Add the library to a Spring Boot project, with or without Thymeleaf.

Source: https://wimdeblauwe.github.io/htmx-spring-boot/6.2.0-SNAPSHOT/getting-started/

The project provides two libraries, which are available on
[Maven Central](https://mvnrepository.com/artifact/io.github.wimdeblauwe/htmx-spring-boot-thymeleaf).
Add the one that fits your project. The included Spring Boot auto-configuration enables the htmx integrations.

See the [compatibility table](https://github.com/wimdeblauwe/htmx-spring-boot#compatibility) for the versions of htmx,
Spring Boot and Java that each version of the library supports.

## With Thymeleaf

`htmx-spring-boot-thymeleaf` provides a [Thymeleaf](https://www.thymeleaf.org/) dialect to easily work with htmx
attributes. It includes `htmx-spring-boot`.

Maven:

```xml
<dependency>
    <groupId>io.github.wimdeblauwe</groupId>
    <artifactId>htmx-spring-boot-thymeleaf</artifactId>
    <version>6.2.0-SNAPSHOT</version>
</dependency>
```

Gradle:

```groovy
implementation 'io.github.wimdeblauwe:htmx-spring-boot-thymeleaf:6.2.0-SNAPSHOT'
```

## Without Thymeleaf

`htmx-spring-boot` provides the annotations and helper classes.

Maven:

```xml
<dependency>
    <groupId>io.github.wimdeblauwe</groupId>
    <artifactId>htmx-spring-boot</artifactId>
    <version>6.2.0-SNAPSHOT</version>
</dependency>
```

Gradle:

```groovy
implementation 'io.github.wimdeblauwe:htmx-spring-boot:6.2.0-SNAPSHOT'
```

## Add htmx to your pages

The library works on the server and does not include the JavaScript of htmx. Add that to your project
[as you prefer](https://four.htmx.org/docs#installing-htmx), for example with a [WebJar](https://www.webjars.org/):

```xml
<dependency>
    <groupId>org.webjars.npm</groupId>
    <artifactId>htmx.org</artifactId>
    <version>4.0.2</version>
</dependency>
```

Then load it in the `<head>` of your pages:

```html
<script defer src="/webjars/htmx.org/4.0.2/dist/htmx.min.js"></script>
```

If you also add the WebJars locator, you don't need the version number in the URL. Spring Boot manages the version of
this dependency:

```xml
<dependency>
    <groupId>org.webjars</groupId>
    <artifactId>webjars-locator-lite</artifactId>
</dependency>
```

```html
<script defer src="/webjars/htmx.org/dist/htmx.min.js"></script>
```

## A first example

This button loads the users into the `div`:

```html
<button hx-get="/users" hx-target="#users">Load users</button>
<div id="users"></div>
```

This controller method is called only if htmx made the request. It also triggers an event in the browser:

```java
@HxRequest
@HxTrigger("usersLoaded")
@GetMapping("/users")
public String users() {
    return "users/list";
}
```

Continue with [Mapping requests](https://wimdeblauwe.github.io/htmx-spring-boot/6.2.0-SNAPSHOT/controllers/mapping-requests.md) and
[Response headers](https://wimdeblauwe.github.io/htmx-spring-boot/6.2.0-SNAPSHOT/controllers/response-headers.md).
