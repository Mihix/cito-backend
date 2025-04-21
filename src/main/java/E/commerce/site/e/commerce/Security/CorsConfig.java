package E.commerce.site.e.commerce.Security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig {

    @Bean
    public WebMvcConfigurer webMvcConfigurer(){
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**")
                        .allowedMethods("GET", "POST", "PUT", "DELETE")
                        .allowedOrigins("*");
            }
        };
    }
}


//@Configuration Annotation:
//
//මෙම annotation එක මගින් Spring Framework ට
// මෙම class එක configuration class එකක් බව දැනුම් දෙයි.
// එනම්, මෙම class එකේ ඇති settings Spring application එක ආරම්භයේදී load කරගනී.

//@Bean Annotation:
//
//@Bean annotation එක මගින් WebMvcConfigurer එකේ instance
// එකක් Spring container එකට register කරයි. මෙය Spring application
// එකේ CORS සැකසුම් (configurations) සක්‍රිය කිරීම සඳහා යොදා ගනී.