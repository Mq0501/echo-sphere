package ForumSite.contorller.swagger;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import springfox.documentation.builders.PathSelectors;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.service.ApiInfo;
import springfox.documentation.service.Contact;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;
import springfox.documentation.swagger2.annotations.EnableSwagger2;

import java.util.ArrayList;

@Configuration
@EnableSwagger2
public class SwaggerConfig {
    @Bean
    public Docket api() {
        return new Docket(DocumentationType.SWAGGER_2)
                .apiInfo(aipInfo())
                //.enable(true)  用不用swagger true 用 false 不用
                .select()
                .apis(RequestHandlerSelectors.basePackage("ForumSite.contorller"))  //扫描指定的包
                .paths(PathSelectors.any())
                .build();
    }

    public ApiInfo aipInfo(){
        return new ApiInfo(
                "Funture论坛",
                "即使再小帆，也能远航！",
                "1.0",
                "urn:tos",
                new Contact("论坛F4", "", ""),
                "Apache 2.0",
                "http://www.apache.org/licenses/LICENSE-2.0",
                new ArrayList());
    }
}
