package ForumSite;


import ForumSite.interceptor.ChickLoginnterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@SpringBootApplication
public class ForumSiteApplicationc implements WebMvcConfigurer {

//    @Autowired
//    ChickLoginnterceptor chickLoginnterceptor;  //创建拦截器的配置类对象
//
//    @Override
//    public void addInterceptors(InterceptorRegistry registry) {
//        registry.addInterceptor(chickLoginnterceptor)
//                .addPathPatterns("/**")  //拦截所有请求路径
//                .excludePathPatterns("/")
//                .excludePathPatterns("/css/**")
//                .excludePathPatterns("/js/**")
//                .excludePathPatterns("/iconfont/**")
//                .excludePathPatterns("/img/**")
//                .excludePathPatterns("/Login")
//                .excludePathPatterns("/Login/**");
//    }

    public static void main(String[] args) {
        SpringApplication.run(ForumSiteApplicationc.class,args);
    }
}
