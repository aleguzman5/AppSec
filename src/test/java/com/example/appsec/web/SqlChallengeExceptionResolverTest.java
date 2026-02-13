package com.example.appsec.web;

import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * Unit tests for {@link SqlChallengeExceptionResolver}.
 */
class SqlChallengeExceptionResolverTest {
    private final SqlChallengeExceptionResolver resolver = new SqlChallengeExceptionResolver();

    /**
     * Verifies that SQL challenge exceptions add debug headers and status.
     */
    @Test
    void addsDebugHeaderForSqlChallengeException() {
        MockHttpServletRequest request = new MockHttpServletRequest();
        MockHttpServletResponse response = new MockHttpServletResponse();
        String sql = "SELECT * FROM users";

        request.setRequestURI("/login");
        resolver.resolveException(request, response, null, new SqlChallengeException(sql));

        assertEquals(sql, response.getHeader("X-Debug-SQL"));
        assertEquals(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, response.getStatus());
    }

    /**
     * Verifies that non-challenge exceptions are ignored.
     */
    @Test
    void ignoresOtherExceptions() {
        MockHttpServletRequest request = new MockHttpServletRequest();
        MockHttpServletResponse response = new MockHttpServletResponse();

        resolver.resolveException(request, response, null, new RuntimeException("boom"));

        assertNull(response.getHeader("X-Debug-SQL"));
    }

    /**
     * Verifies that the resolver chooses the view name from the request URI.
     */
    @Test
    void resolvesViewNameFromRequestUri() {
        MockHttpServletRequest request = new MockHttpServletRequest();
        MockHttpServletResponse response = new MockHttpServletResponse();
        String sql = "SELECT * FROM users";

        request.setRequestURI("/products");
        var mav = resolver.resolveException(request, response, null, new SqlChallengeException(sql));

        assertEquals("products", mav.getViewName());
        assertEquals("SQL Injection", mav.getModel().get("vulnerabilityName"));
    }

    /**
     * Verifies that the resolver maps the root path to the landing page.
     */
    @Test
    void resolvesHomeViewForRoot() {
        MockHttpServletRequest request = new MockHttpServletRequest();
        MockHttpServletResponse response = new MockHttpServletResponse();
        String sql = "SELECT * FROM users";

        request.setRequestURI("/");
        var mav = resolver.resolveException(request, response, null, new SqlChallengeException(sql));

        assertEquals("home", mav.getViewName());
    }
}
