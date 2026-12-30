package io.github.wimdeblauwe.htmx.spring.boot.mvc;

import org.junit.jupiter.api.Test;

import java.time.Duration;

import static org.assertj.core.api.Assertions.assertThat;

public class HtmxReswapTest {

    @Test
    void testFocusScrollFalse() {
        var reswap = HtmxReswap.innerHtml().focusScroll(false);
        assertThat(reswap).hasToString("innerHTML focusScroll:false");
    }

    @Test
    void testFocusScrollTrue() {
        var reswap = HtmxReswap.innerHtml().focusScroll(true);
        assertThat(reswap).hasToString("innerHTML focusScroll:true");
    }

    @Test
    void testScrollBottom() {
        var reswap = HtmxReswap.innerHtml().scroll(HtmxReswap.Position.BOTTOM);
        assertThat(reswap).hasToString("innerHTML scroll:bottom");
    }

    @Test
    void testScrollBottomWithTarget() {
        var reswap = HtmxReswap.innerHtml()
                               .scroll(HtmxReswap.Position.BOTTOM)
                               .scrollTarget("#target");

        assertThat(reswap).hasToString("innerHTML scroll:bottom scrollTarget:#target");
    }

    @Test
    void testScrollTop() {
        var reswap = HtmxReswap.innerHtml().scroll(HtmxReswap.Position.TOP);
        assertThat(reswap).hasToString("innerHTML scroll:top");
    }

    @Test
    void testScrollTopWithTarget() {
        var reswap = HtmxReswap.innerHtml()
                               .scroll(HtmxReswap.Position.TOP)
                               .scrollTarget("#target");

        assertThat(reswap).hasToString("innerHTML scroll:top scrollTarget:#target");
    }

    @Test
    void testSettle() {
        var reswap = HtmxReswap.innerHtml().settle(Duration.ofMillis(200));
        assertThat(reswap).hasToString("innerHTML settle:200ms");
    }

    @Test
    void testShowBottom() {
        var reswap = HtmxReswap.innerHtml().show(HtmxReswap.Position.BOTTOM);
        assertThat(reswap).hasToString("innerHTML show:bottom");
    }

    @Test
    void testShowBottomWithTarget() {
        var reswap = HtmxReswap.innerHtml()
                               .show(HtmxReswap.Position.BOTTOM)
                               .showTarget("#target");

        assertThat(reswap).hasToString("innerHTML show:bottom showTarget:#target");
    }

    @Test
    void testShowTop() {
        var reswap = HtmxReswap.innerHtml().show(HtmxReswap.Position.TOP);
        assertThat(reswap).hasToString("innerHTML show:top");
    }

    @Test
    void testShowTopWithTarget() {
        var reswap = HtmxReswap.innerHtml()
                               .show(HtmxReswap.Position.TOP)
                               .showTarget("#target");

        assertThat(reswap).hasToString("innerHTML show:top showTarget:#target");
    }

    @Test
    void testSwap() {
        var reswap = HtmxReswap.innerHtml().swap(Duration.ofMillis(200));
        assertThat(reswap).hasToString("innerHTML swap:200ms");
    }

    @Test
    void testSwapTypes() {
        assertThat(HtmxReswap.after()).hasToString("after");
        assertThat(HtmxReswap.afterBegin()).hasToString("afterbegin");
        assertThat(HtmxReswap.afterEnd()).hasToString("afterend");
        assertThat(HtmxReswap.append()).hasToString("append");
        assertThat(HtmxReswap.before()).hasToString("before");
        assertThat(HtmxReswap.beforeBegin()).hasToString("beforebegin");
        assertThat(HtmxReswap.beforeEnd()).hasToString("beforeend");
        assertThat(HtmxReswap.delete()).hasToString("delete");
        assertThat(HtmxReswap.innerHtml()).hasToString("innerHTML");
        assertThat(HtmxReswap.innerMorph()).hasToString("innerMorph");
        assertThat(HtmxReswap.none()).hasToString("none");
        assertThat(HtmxReswap.outerHtml()).hasToString("outerHTML");
        assertThat(HtmxReswap.outerMorph()).hasToString("outerMorph");
        assertThat(HtmxReswap.outerSync()).hasToString("outerSync");
        assertThat(HtmxReswap.prepend()).hasToString("prepend");
        assertThat(HtmxReswap.textContent()).hasToString("textContent");
        assertThat(HtmxReswap.upsert()).hasToString("upsert");
    }

    @Test
    void testTransition() {
        var reswap = HtmxReswap.innerHtml().transition();
        assertThat(reswap).hasToString("innerHTML transition:true");
    }

    @Test
    void testTarget() {
        var reswap = HtmxReswap.innerHtml().target("#container");
        assertThat(reswap).hasToString("innerHTML target:#container");
    }

    @Test
    void testSelectorsWithSpacesOrCommasAreQuoted() {
        var reswap = HtmxReswap.innerHtml()
                               .scroll(HtmxReswap.Position.TOP)
                               .scrollTarget("closest div")
                               .show(HtmxReswap.Position.TOP)
                               .showTarget("#a,#b")
                               .target("find [title=\"x\"]");

        assertThat(reswap).hasToString("innerHTML scroll:top scrollTarget:\"closest div\" show:top showTarget:\"#a,#b\" target:'find [title=\"x\"]'");
    }

    @Test
    void testIgnoreTitle() {
        var reswap = HtmxReswap.innerHtml().ignoreTitle();
        assertThat(reswap).hasToString("innerHTML ignoreTitle:true");
    }

    @Test
    void testStrip() {
        var reswap = HtmxReswap.innerHtml().strip();
        assertThat(reswap).hasToString("innerHTML strip:true");
    }

    @Test
    void testSwapEmpty() {
        var reswap = HtmxReswap.innerHtml().swapEmpty();
        assertThat(reswap).hasToString("innerHTML swapEmpty:true");
    }

}
