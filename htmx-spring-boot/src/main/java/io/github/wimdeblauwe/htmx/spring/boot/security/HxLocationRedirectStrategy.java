package io.github.wimdeblauwe.htmx.spring.boot.security;

import io.github.wimdeblauwe.htmx.spring.boot.mvc.HtmxResponseHeader;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.security.web.DefaultRedirectStrategy;
import org.springframework.security.web.RedirectStrategy;
import org.springframework.security.web.util.UrlUtils;

import java.io.IOException;

import static io.github.wimdeblauwe.htmx.spring.boot.mvc.HtmxRequestHeader.HX_REQUEST;
import static io.github.wimdeblauwe.htmx.spring.boot.mvc.HtmxResponseHeader.HX_LOCATION;
import static org.springframework.http.HttpStatus.OK;

/**
 * htmx-friendly redirect strategy to be used with any security handler that performs redirects.
 * <p>
 * When instantiated by the default constructor, it checks for htmx requests and responds with {@link HttpStatus#OK},
 * including the target URL in the {@link HtmxResponseHeader#HX_LOCATION} header.
 * <p>
 * For non-htmx requests, it delegates to the {@link DefaultRedirectStrategy}.
 * <p>
 * For both, a URL that is not absolute is relative to the context path of the application.
 *
 * @author LC Nicolau
 * @see <a href="https://four.htmx.org/reference/headers/HX-Location">HX-Location</a>
 * @see <a href="https://four.htmx.org/reference/headers#response">HTTP Response Headers</a>
 * @since 5.0.0
 */
public class HxLocationRedirectStrategy implements RedirectStrategy {

    private final HttpStatus status;
    private final RedirectStrategy delegate;

    public HxLocationRedirectStrategy() {
        this(OK);
    }

    public HxLocationRedirectStrategy(HttpStatus status) {
        this.status = status;
        this.delegate = new DefaultRedirectStrategy();
    }

    @Override
    public void sendRedirect(HttpServletRequest request, HttpServletResponse response, String url) throws IOException {
        if (request.getHeader(HX_REQUEST.getValue()) == null) {
            delegate.sendRedirect(request, response, url);
        } else {
            this.sendHxLocationRedirect(request, response, redirectUrl(request, response, url));
        }
    }

    /**
     * Same as {@link DefaultRedirectStrategy} does for other requests: everything but an absolute URL is
     * relative to the context path.
     */
    private static String redirectUrl(HttpServletRequest request, HttpServletResponse response, String url) {
        return response.encodeRedirectURL(UrlUtils.isAbsoluteUrl(url) ? url : request.getContextPath() + url);
    }

    protected void sendHxLocationRedirect(HttpServletRequest request, HttpServletResponse response, String url) throws IOException {
        response.setHeader(HX_LOCATION.getValue(), url);
        response.setStatus(status.value());
        response.getWriter().flush();
    }

}
