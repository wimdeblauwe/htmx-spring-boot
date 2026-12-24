package io.github.wimdeblauwe.htmx.spring.boot.security;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.security.web.RedirectStrategy;

import static org.assertj.core.api.Assertions.assertThat;

class HxLocationRedirectStrategyTest {

    @ParameterizedTest
    @CsvSource({
            "'',   /login?error,              /login?error",
            "/app, /login?error,              /app/login?error",
            "/app, https://example.com/login, https://example.com/login"
    })
    void sameTargetWithAndWithoutHtmx(String contextPath, String url, String expected) throws Exception {
        assertThat(redirect(new HxLocationRedirectStrategy(), contextPath, url, false).getRedirectedUrl()).isEqualTo(expected);
        assertThat(redirect(new HxLocationRedirectStrategy(), contextPath, url, true).getHeader("HX-Location")).isEqualTo(expected);
        assertThat(redirect(new HxLocationBoostedRedirectStrategy(), contextPath, url, true).getHeader("HX-Location"))
                .contains("\"path\":\"" + expected + "\"");
    }

    private static MockHttpServletResponse redirect(RedirectStrategy strategy, String contextPath, String url, boolean htmx) throws Exception {
        var request = new MockHttpServletRequest("GET", contextPath + "/page");
        request.setContextPath(contextPath);
        if (htmx) {
            request.addHeader("HX-Request", "true");
        }
        var response = new MockHttpServletResponse();
        strategy.sendRedirect(request, response, url);
        return response;
    }

}
