package ForumSite.contorller.swagger;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@Component
public class SwaggerInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 在这里编写逻辑判断请求是否是Swagger相关的，如果是，则放行请求
        // 例如，可以通过请求路径或请求参数进行判断
        String requestUri = request.getRequestURI();
        if (requestUri.contains("/swagger") || requestUri.contains("/v2/api-docs")) {
            return true;
        }
        return true;
    }
}
