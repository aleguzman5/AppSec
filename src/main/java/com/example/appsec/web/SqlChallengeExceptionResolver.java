package com.example.appsec.web;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerExceptionResolver;
import org.springframework.web.servlet.ModelAndView;

/**
 * Converts {@link SqlChallengeException} into a challenge response with debug headers.
 */
@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
public class SqlChallengeExceptionResolver implements HandlerExceptionResolver {
    /**
     * Handles SQL challenge exceptions by populating response headers and a view.
     *
     * @param request current request
     * @param response current response
     * @param handler handler that was executing
     * @param ex exception thrown
     * @return a model and view when handled, otherwise {@code null}
     */
    @Override
    public ModelAndView resolveException(HttpServletRequest request,
                                         HttpServletResponse response,
                                         Object handler,
                                         Exception ex) {
        if (ex instanceof SqlChallengeException sqlEx) {
            response.setHeader("X-Debug-SQL", sqlEx.getSql());
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.setHeader("Cache-Control", "no-store, no-cache, must-revalidate");
            response.setHeader("Pragma", "no-cache");
            response.setDateHeader("Expires", 0);
            String viewName = resolveViewName(request.getRequestURI());
            ModelAndView mav = new ModelAndView(viewName);
            mav.addObject("vulnerabilityName", "SQL Injection");
            return mav;
        }

        return null;
    }

    /**
     * Resolves a view name based on the request path.
     *
     * @param requestUri request URI or {@code null}
     * @return view name for Thymeleaf rendering
     */
    private String resolveViewName(String requestUri) {
        if (requestUri == null || requestUri.isBlank() || "/".equals(requestUri)) {
            return "home";
        }

        if ("/login".equals(requestUri)) {
            return "login";
        }

        String trimmed = requestUri.startsWith("/") ? requestUri.substring(1) : requestUri;
        return trimmed.isBlank() ? "login" : trimmed;
    }
}
