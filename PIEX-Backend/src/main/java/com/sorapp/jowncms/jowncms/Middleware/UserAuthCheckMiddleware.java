package com.sorapp.jowncms.jowncms.Middleware;

import com.sorapp.jowncms.jowncms.Function.Encript.EncriptService;
import com.sorapp.jowncms.jowncms.Models.users_tbl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Arrays;
import java.util.Optional;

@Component
public class UserAuthCheckMiddleware implements HandlerInterceptor {

    private static final Logger logger = LoggerFactory.getLogger(UserAuthCheckMiddleware.class);
    private static final String AUTH_COOKIE_NAME = "auth";
    private static final String USER_ATTRIBUTE = "authenticated_user";
    private static final String REQUIRED_USER_TYPE = "USER";

    @Autowired
    private EncriptService encryptionService;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws IOException {

        try {
            Optional<String> authCookieValue = getAuthCookieValue(request);

            if (!authCookieValue.isPresent()) {
                logger.debug("No auth cookie found, redirecting to login");
                redirectToLogin(response);
                return false;
            }

            Optional<users_tbl> user = authenticateUser(authCookieValue.get());

            if (user.isPresent()) {
                // Store user in request scope instead of static variable
                request.setAttribute(USER_ATTRIBUTE, user.get());
                logger.debug("User authenticated successfully: {}", user.get().getUsername());
                return true;
            } else {
                logger.warn("Authentication failed for cookie value");
                clearAuthCookie(response);
                redirectToLogin(response);
                return false;
            }

        } catch (Exception e) {
            logger.error("Unexpected error in authentication middleware", e);
            clearAuthCookie(response);
            redirectToLogin(response);
            return false;
        }
    }

    private Optional<String> getAuthCookieValue(HttpServletRequest request) {
        Cookie[] cookies = request.getCookies();

        if (cookies == null) {
            return Optional.empty();
        }

        return Arrays.stream(cookies)
                .filter(cookie -> AUTH_COOKIE_NAME.equals(cookie.getName()))
                .map(Cookie::getValue)
                .filter(value -> value != null && !value.trim().isEmpty())
                .findFirst();
    }

    private Optional<users_tbl> authenticateUser(String encryptedAuth) {
        try {
            String decryptedJson = encryptionService.DEC(encryptedAuth);

            if (decryptedJson == null || decryptedJson.trim().isEmpty()) {
                logger.warn("Decrypted auth data is empty");
                return Optional.empty();
            }

            users_tbl user = new users_tbl().FromJson(decryptedJson);

            if (isValidUser(user)) {
                return Optional.of(user);
            } else {
                logger.warn("Invalid user data or insufficient permissions");
                return Optional.empty();
            }

        } catch (Exception e) {
            logger.error("Error during user authentication", e);
            return Optional.empty();
        }
    }

    private boolean isValidUser(users_tbl user) {
        return user != null
                && user.getUser_type() != null
                && user.getUser_type().contains(REQUIRED_USER_TYPE)
                && user.getUsername() != null
                && !user.getUsername().trim().isEmpty();
    }

    private void clearAuthCookie(HttpServletResponse response) {
        Cookie authCookie = new Cookie(AUTH_COOKIE_NAME, null);
        authCookie.setPath("/");
        authCookie.setMaxAge(0);
        authCookie.setHttpOnly(true); // Security improvement
        response.addCookie(authCookie);
        logger.debug("Auth cookie cleared");
    }

    private void redirectToLogin(HttpServletResponse response) throws IOException {
        response.sendRedirect("/Login");
    }

    // Utility method to get authenticated user from request
    public static users_tbl getAuthenticatedUser(HttpServletRequest request) {
        return (users_tbl) request.getAttribute(USER_ATTRIBUTE);
    }
}