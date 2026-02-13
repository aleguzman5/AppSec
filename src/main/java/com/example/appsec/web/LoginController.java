package com.example.appsec.web;

import com.example.appsec.service.LoginService;
import com.example.appsec.service.LoginService.LoginResult;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Serves login pages and handles login submissions.
 */
@Controller
public class LoginController {
    private final LoginService loginService;

    /**
     * Creates the controller with its login service dependency.
     *
     * @param loginService login service
     */
    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }

    /**
     * Renders the login page.
     *
     * @return Thymeleaf view name for the login page
     */
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    /**
     * Processes login submissions and populates the result view.
     *
     * @param username provided username
     * @param password provided password
     * @param model model used by the view
     * @return view name for the login result
     */
    @PostMapping("/login")
    public String login(@RequestParam("username") String username,
                        @RequestParam("password") String password,
                        Model model) {
        LoginResult result = loginService.login(username, password);

        if (result.error() != null) {
            throw new SqlChallengeException(result.sql());
        }

        populateModel(model, result.message(), result.sql(), result.error());
        return "result";
    }

    /**
     * Adds result attributes used by the view layer.
     *
     * @param model model used by the view
     * @param message user-facing message
     * @param sql raw SQL text when available
     * @param error error message when available
     */
    private void populateModel(Model model, String message, String sql, String error) {
        model.addAttribute("message", message);
        model.addAttribute("sql", sql);
        model.addAttribute("error", error);
    }
}
