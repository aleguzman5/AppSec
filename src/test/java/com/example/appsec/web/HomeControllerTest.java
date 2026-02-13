package com.example.appsec.web;

import org.junit.jupiter.api.Test;
import org.springframework.ui.ExtendedModelMap;
import org.springframework.ui.Model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit tests for {@link HomeController}.
 */
class HomeControllerTest {
    /**
     * Verifies that the landing page returns all products when no query is provided.
     */
    @Test
    void returnsAllProductsWhenQueryMissing() {
        HomeController controller = new HomeController();
        Model model = new ExtendedModelMap();

        String view = controller.homePage(null, model);

        assertEquals("home", view);
        assertEquals(9, model.getAttribute("totalCount"));
        assertEquals(9, model.getAttribute("resultCount"));
        assertEquals("", model.getAttribute("query"));
        assertNull(model.getAttribute("vulnerabilityName"));
    }

    /**
     * Verifies that partial matches filter the product list.
     */
    @Test
    void filtersProductsByPartialQuery() {
        HomeController controller = new HomeController();
        Model model = new ExtendedModelMap();

        controller.homePage("coffee", model);

        assertEquals(9, model.getAttribute("totalCount"));
        assertEquals(1, model.getAttribute("resultCount"));
        assertEquals("coffee", model.getAttribute("query"));
    }

    /**
     * Verifies that the exact demo payload triggers the simulated alert and challenge banner.
     */
    @Test
    void triggersSimulatedAlertForExactPayload() {
        HomeController controller = new HomeController();
        Model model = new ExtendedModelMap();
        String payload = "<iframe src=\"javascript:alert(`xss`)\">";

        controller.homePage(payload, model);

        assertEquals("Perform a DOM XSS attack", model.getAttribute("vulnerabilityName"));
        assertTrue((Boolean) model.getAttribute("simulateXssAlert"));
    }
}
