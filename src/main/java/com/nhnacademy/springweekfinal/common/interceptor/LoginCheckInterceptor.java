package com.nhnacademy.springweekfinal.common.interceptor;

import com.nhnacademy.springweekfinal.user.domain.User;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class LoginCheckInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("loginUser") == null) {
            response.sendRedirect("/cs/login");
            return false;
        }

        // 관리자 전용 경로는 ROLE_ADMIN만 접근 가능
        String uri = request.getRequestURI();
        if (uri.startsWith("/cs/admin")) {
            User user = (User) session.getAttribute("loginUser");
            if (!"ROLE_ADMIN".equals(user.getRole())) {
                response.sendRedirect("/cs/");
                return false;
            }
        }

        return true;
    }
}
