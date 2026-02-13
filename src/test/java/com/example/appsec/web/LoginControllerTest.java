package com.example.appsec.web;

import com.example.appsec.service.LoginService;
import com.example.appsec.service.LoginService.LoginResult;
import org.junit.jupiter.api.Test;
import org.springframework.ui.ExtendedModelMap;
import org.springframework.ui.Model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

/**
 * Unit tests for {@link LoginController}.
 */
class LoginControllerTest {
    /**
     * Verifies that successful logins render the result view with model attributes.
     */
    @Test
    void rendersResultForSuccessfulLogin() {
        LoginService service = mock(LoginService.class);
        LoginController controller = new LoginController(service);
        Model model = new ExtendedModelMap();

        when(service.login("admin", "secret"))
                .thenReturn(new LoginResult("Welcome, admin!", null, null));

        String view = controller.login("admin", "secret", model);

        assertEquals("result", view);
        assertEquals("Welcome, admin!", model.getAttribute("message"));
        assertNull(model.getAttribute("sql"));
        assertNull(model.getAttribute("error"));
    }

    /**
     * Verifies that SQL errors raise the challenge exception.
     */
    @Test
    void throwsSqlChallengeExceptionWhenSqlErrorOccurs() {
        LoginService service = mock(LoginService.class);
        LoginController controller = new LoginController(service);
        Model model = new ExtendedModelMap();

        when(service.login("'", "x"))
                .thenReturn(new LoginResult("Database error", "SELECT *", "syntax"));

        SqlChallengeException ex = assertThrows(SqlChallengeException.class,
                () -> controller.login("'", "x", model));

        assertEquals("SELECT *", ex.getSql());
    }
}
