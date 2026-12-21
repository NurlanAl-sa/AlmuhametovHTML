package com.example.demo.config;
import jakarta.servlet.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
@Component
public class AdminInterceptor implements HandlerInterceptor {
    @Override public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        if (!"ADMIN".equals(request.getSession().getAttribute("role"))) {
            response.sendRedirect("/login?denied"); return false;
        }
        return true;
    }
}
