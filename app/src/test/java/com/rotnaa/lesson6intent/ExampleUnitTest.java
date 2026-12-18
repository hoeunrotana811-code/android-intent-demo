package com.rotnaa.lesson6intent;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

/**
 * Local unit tests for Lesson6Intent helpers.
 */
public class ExampleUnitTest {

    @Test
    public void normalizeWebUrl_blankOrNull_returnsDefault() {
        assertEquals(UiUtils.DEFAULT_WEB_URL, UiUtils.normalizeWebUrl(null));
        assertEquals(UiUtils.DEFAULT_WEB_URL, UiUtils.normalizeWebUrl(""));
        assertEquals(UiUtils.DEFAULT_WEB_URL, UiUtils.normalizeWebUrl("   "));
    }

    @Test
    public void normalizeWebUrl_withoutScheme_prependsHttps() {
        assertEquals("https://example.com", UiUtils.normalizeWebUrl("  example.com  "));
    }

    @Test
    public void normalizeWebUrl_withHttpOrHttps_preservesAndNormalizesScheme() {
        assertEquals("http://example.com", UiUtils.normalizeWebUrl("http://example.com"));
        assertEquals("https://example.com/path", UiUtils.normalizeWebUrl("HTTPS://example.com/path"));
    }
}
