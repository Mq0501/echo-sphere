package ForumSite.interceptor;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@Component
public class ChickLoginnterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        HttpSession session = request.getSession();
        Integer userId = (Integer) session.getAttribute("userId");
        String nickname = (String) session.getAttribute("nickname");
        String userVatar = (String) session.getAttribute("userVatar");
        if(userId != null && nickname != null && userVatar != null){
            return true;
        } else {
            response.sendRedirect("/Login/LoginOut");
            return false;
        }
    }
}
