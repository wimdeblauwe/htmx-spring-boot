package io.github.wimdeblauwe.htmx.spring.boot.mvc;

import org.jspecify.annotations.Nullable;

import java.time.Duration;
import java.util.Objects;

/**
 * Represents a HX-Reswap response header value.
 *
 * @see <a href="https://four.htmx.org/reference/attributes/hx-swap">hx-swap</a>
 * @since 3.1
 */
public class HtmxReswap {

    private final HxSwapType type;
    private @Nullable Duration swap;
    private @Nullable Duration settle;
    private @Nullable Position scroll;
    private @Nullable String scrollTarget;
    private @Nullable Position show;
    private @Nullable String showTarget;
    private boolean transition;
    private @Nullable Boolean focusScroll;
    private boolean ignoreTitle;
    private @Nullable String target;
    private boolean strip;
    private boolean swapEmpty;

    HtmxReswap(HxSwapType type) {
        this.type = type;
    }

    /**
     * Use the default swap behavior as configured by {@code htmx.config.defaultSwapStyle}
     * or {@code innerHTML} for boosted requests.
     */
    public static HtmxReswap defaultSwap() {
        return new HtmxReswap(HxSwapType.DEFAULT);
    }

    /**
     * Insert the response before the first child of the target element.
     *
     * @deprecated Use {@link #prepend()} instead.
     */
    @Deprecated
    public static HtmxReswap afterBegin() {
        return new HtmxReswap(HxSwapType.AFTER_BEGIN);
    }

    /**
     * Insert the response before the target element.
     *
     * @deprecated Use {@link #before()} instead.
     */
    @Deprecated
    public static HtmxReswap beforeBegin() {
        return new HtmxReswap(HxSwapType.BEFORE_BEGIN);
    }

    /**
     * Insert the response after the last child of the target element.
     *
     * @deprecated Use {@link #append()} instead.
     */
    @Deprecated
    public static HtmxReswap beforeEnd() {
        return new HtmxReswap(HxSwapType.BEFORE_END);
    }

    /**
     * Deletes the target element regardless of the response.
     */
    public static HtmxReswap delete() {
        return new HtmxReswap(HxSwapType.DELETE);
    }

    /**
     * Replace the inner HTML of the target element.
     */
    public static HtmxReswap innerHtml() {
        return new HtmxReswap(HxSwapType.INNER_HTML);
    }

    /**
     * Does not append the response to the target element (out-of-band elements or partials will still be processed).
     */
    public static HtmxReswap none() {
        return new HtmxReswap(HxSwapType.NONE);
    }

    /**
     * Replace the entire target element with the response.
     */
    public static HtmxReswap outerHtml() {
        return new HtmxReswap(HxSwapType.OUTER_HTML);
    }

    /**
     * Replaces the text content of the element without parsing the response as HTML.
     *
     * @since 6.0.0
     */
    public static HtmxReswap textContent() {
        return new HtmxReswap(HxSwapType.TEXT_CONTENT);
    }

    /**
     * Insert the response before the target element.
     *
     * @since 6.0.0
     */
    public static HtmxReswap before() {
        return new HtmxReswap(HxSwapType.BEFORE);
    }

    /**
     * Insert the response before the first child of the target element.
     *
     * @since 6.0.0
     */
    public static HtmxReswap prepend() {
        return new HtmxReswap(HxSwapType.PREPEND);
    }

    /**
     * Insert the response after the last child of the target element.
     *
     * @since 6.0.0
     */
    public static HtmxReswap append() {
        return new HtmxReswap(HxSwapType.APPEND);
    }

    /**
     * Insert the response after the target element.
     *
     * @deprecated Use {@link #after()} instead.
     */
    @Deprecated
    public static HtmxReswap afterEnd() {
        return new HtmxReswap(HxSwapType.AFTER_END);
    }

    /**
     * Insert the response after the target element.
     *
     * @since 6.0.0
     */
    public static HtmxReswap after() {
        return new HtmxReswap(HxSwapType.AFTER);
    }

    /**
     * Morphs the response inside the element, preserving state and focus.
     *
     * @since 6.0.0
     */
    public static HtmxReswap innerMorph() {
        return new HtmxReswap(HxSwapType.INNER_MORPH);
    }

    /**
     * Morphs the response with the entire element, preserving state and focus.
     *
     * @since 6.0.0
     */
    public static HtmxReswap outerMorph() {
        return new HtmxReswap(HxSwapType.OUTER_MORPH);
    }

    /**
     * Morphs the target’s attributes, then replaces its children.
     *
     * @since 6.0.0
     */
    public static HtmxReswap outerSync() {
        return new HtmxReswap(HxSwapType.OUTER_SYNC);
    }

    /**
     * Updates existing elements by ID and inserts new ones.
     * <p>
     * <b>Note:</b>
     * Requires the <a href="https://four.htmx.org/extensions/hx-upsert">hx-upsert</a> extension.
     *
     * @since 6.0.0
     */
    public static HtmxReswap upsert() {
        return new HtmxReswap(HxSwapType.UPSERT);
    }

    public @Nullable Boolean getFocusScroll() {
        return focusScroll;
    }

    public @Nullable Position getScroll() {
        return scroll;
    }

    public @Nullable String getScrollTarget() {
        return scrollTarget;
    }

    public @Nullable Duration getSettle() {
        return settle;
    }

    public @Nullable Position getShow() {
        return show;
    }

    public @Nullable String getShowTarget() {
        return showTarget;
    }

    public @Nullable Duration getSwap() {
        return swap;
    }

    public HxSwapType getType() {
        return type;
    }

    public boolean isTransition() {
        return transition;
    }

    public @Nullable String getTarget() {
        return target;
    }

    public boolean isIgnoreTitle() {
        return ignoreTitle;
    }

    public boolean isStrip() {
        return strip;
    }

    public boolean isSwapEmpty() {
        return swapEmpty;
    }

    /**
     * Returns a string representation for use as an HTTP header value.
     *
     * @return the value
     */
    public String toHeaderValue() {

        var value = new StringBuilder();
        value.append(type.getValue());

        if (transition) {
            value.append(" transition:true");
        }
        if (focusScroll != null) {
            value.append(" focusScroll:").append(focusScroll);
        }
        if (swap != null) {
            value.append(" swap:").append(swap.toMillis()).append("ms");
        }
        if (settle != null) {
            value.append(" settle:").append(settle.toMillis()).append("ms");
        }
        if (scroll != null) {
            value.append(" scroll:").append(scroll.getValue());
            if (scroll != Position.NONE && scrollTarget != null) {
                value.append(" scrollTarget:").append(quoteIfNeeded(scrollTarget));
            }
        }
        if (show != null) {
            value.append(" show:").append(show.getValue());
            if (show != Position.NONE && showTarget != null) {
                value.append(" showTarget:").append(quoteIfNeeded(showTarget));
            }
        }
        if (target != null) {
            value.append(" target:").append(quoteIfNeeded(target));
        }
        if (ignoreTitle) {
            value.append(" ignoreTitle:true");
        }
        if (strip) {
            value.append(" strip:true");
        }
        if (swapEmpty) {
            value.append(" swapEmpty:true");
        }

        return value.toString().trim();
    }

    /**
     * Quotes a selector such as {@code closest div}, because htmx ends an unquoted value at a space or a comma.
     */
    private static String quoteIfNeeded(String cssSelector) {
        if (cssSelector.chars().noneMatch(c -> c == ',' || Character.isWhitespace(c))) {
            return cssSelector;
        }
        // htmx has no escape character for quotes
        String quote = cssSelector.contains("\"") ? "'" : "\"";
        return quote + cssSelector + quote;
    }

    /**
     * Enable or disable auto-scrolling to focused inputs between requests.
     *
     * @param enabled {@code true} if auto-scrolling to focused inputs between requests is enabled, otherwise {@code false}
     * @return self
     */
    public HtmxReswap focusScroll(boolean enabled) {
        this.focusScroll = enabled;
        return this;
    }

    /**
     * Changes the scrolling behavior of the target element.
     *
     * @param position top or bottom
     * @return self
     */
    public HtmxReswap scroll(Position position) {
        this.scroll = position;
        return this;
    }

    /**
     * Used to target a different element for scrolling.
     *
     * @param cssSelector an extended <a href="https://four.htmx.org/reference/attributes/hx-target#extended-selectors">CSS selector</a> pointing to the target element.
     * @return self
     */
    public HtmxReswap scrollTarget(String cssSelector) {
        this.scrollTarget = cssSelector;
        return this;
    }

    /**
     * Set the time that should elapse between the swap and the settle logic.
     *
     * @param duration the time to wait
     * @return self
     */
    public HtmxReswap settle(Duration duration) {
        this.settle = duration;
        return this;
    }

    /**
     * Changes the scrolling behavior of the target element.
     *
     * @param position top or bottom
     * @return self
     */
    public HtmxReswap show(Position position) {
        this.show = position;
        return this;
    }

    /**
     * Used to target a different element for showing.
     *
     * @param cssSelector an extended <a href="https://four.htmx.org/reference/attributes/hx-target#extended-selectors">CSS selector</a> pointing to the target element.
     * @return self
     */
    public HtmxReswap showTarget(String cssSelector) {
        this.showTarget = cssSelector;
        return this;
    }

    /**
     * Set the time that should elapse after receiving a response to swap the content.
     *
     * @param duration the time to wait
     * @return self
     */
    public HtmxReswap swap(Duration duration) {
        this.swap = duration;
        return this;
    }

    @Override
    public boolean equals(Object o) {

        if (this == o) {
            return true;
        }

        return o instanceof HtmxReswap that &&
                transition == that.transition &&
                type == that.type &&
                Objects.equals(swap, that.swap) &&
                Objects.equals(settle, that.settle) &&
                scroll == that.scroll &&
                Objects.equals(scrollTarget, that.scrollTarget) &&
                show == that.show &&
                Objects.equals(showTarget, that.showTarget) &&
                Objects.equals(focusScroll, that.focusScroll);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, swap, settle, scroll, scrollTarget, show, showTarget, transition, focusScroll);
    }

    @Override
    public String toString() {
        return toHeaderValue();
    }

    /**
     * Enables the use of the new
     * <a href="https://developer.mozilla.org/en-US/docs/Web/API/View_Transitions_API">View Transitions API</a>
     * when a swap occurs.
     *
     * @return self
     */
    public HtmxReswap transition() {
        this.transition = true;
        return this;
    }

    /**
     * Prevents updating the page {@code <title>}.
     *
     * @return self
     * @since 6.0.0
     */
    public HtmxReswap ignoreTitle() {
        this.ignoreTitle = true;
        return this;
    }

    /**
     * Sets the swap target.
     *
     * @param cssSelector an extended <a href="https://four.htmx.org/reference/attributes/hx-target#extended-selectors">CSS selector</a> pointing to the target element.
     * @return self
     * @since 6.0.0
     */
    public HtmxReswap target(String cssSelector) {
        this.target = cssSelector;
        return this;
    }

    /**
     * Strips the outermost element from the response.
     *
     * @return self
     * @since 6.0.0
     */
    public HtmxReswap strip() {
        this.strip = true;
        return this;
    }

    /**
     * Swap the response into the target element even if the response is empty, once htmx has extracted the hx-swap-oob elements.
     *
     * @return self
     * @since 6.0.0
     */
    public HtmxReswap swapEmpty() {
        this.swapEmpty = true;
        return this;
    }

    /**
     * Represents the position values used for {@link #scroll} or {@link #show}.
     */
    public enum Position {

        NONE("none"),
        TOP("top"),
        BOTTOM("bottom");

        private final String value;

        Position(String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }
    }

}
