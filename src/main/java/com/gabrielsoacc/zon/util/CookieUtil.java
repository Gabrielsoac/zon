package com.gabrielsoacc.zon.util;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.util.WebUtils;

@Component
public class CookieUtil {

    @Value("${cookie.jwt.secure}")
    boolean secure;

    @Value("cookie.jwt.name")
    String jwtTokenName;

    public Cookie createAccessTokenCookie(String token, Long duration) {
        Cookie cookie = new Cookie(jwtTokenName, token);
        cookie.setMaxAge(duration.intValue());
        cookie.setHttpOnly(true);
        cookie.setSecure(secure);
        cookie.setPath("/");
        return cookie;
    }

    public Cookie clearCookie(String cookieName){
        Cookie cookie = new Cookie(cookieName, null);
        cookie.setPath("/");
        cookie.setHttpOnly(true);
        cookie.setMaxAge(0);
        return cookie;
    }

    public String extractToken(HttpServletRequest request, String cookieName) {
        Cookie cookie = WebUtils.getCookie(request, cookieName);
        return cookie != null ? cookie.getValue() : null;
    }
}
