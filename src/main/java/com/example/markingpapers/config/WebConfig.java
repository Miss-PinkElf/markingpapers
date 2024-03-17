package com.example.markingpapers.config;


import com.example.markingpapers.filter.LoginCheckFilter;
import com.example.markingpapers.interceptor.LoginCheckInterceptor;
import jakarta.annotation.Resource;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    /*跨源资源共享（CORS）是一个安全特性，它允许或拒绝来自不同源的请求。
    在开发期间，由于前端和后端通常在不同的端口上运行，因此需要CORS设置
    。但在生产环境中，前后端通常配置成共享相同的源
    （例如，通过使用相同的域名和不同的路径，或是将前端资源作为静态文件由后端服务托管）
    。
    跨域
    */
   @Resource(name = "loginCheckInterceptor")
    LoginCheckInterceptor loginCheckInterceptor;
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**") // 允许跨域的路径
                .allowedOrigins("http://127.0.0.1","http://127.0.0.1:5173", "http://misspinkelf.nat300.top/","http://h5mnu3.natappfree.cc")// 前端服务器地址 allowedOrigins("http://127.0.0.1:5173") // 前端服务器地址
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS") // 允许的HTTP方法
                .allowedHeaders("*") // 允许所有头
                .allowCredentials(true) // 是否允许证书（cookies）
                .maxAge(3600); // 预检请求的缓存时间（秒）
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(loginCheckInterceptor).addPathPatterns("/**").excludePathPatterns("/Login");//拦截所有资源
    }

   //@Bean
    public FilterRegistrationBean<LoginCheckFilter> loggingFilter() {
        FilterRegistrationBean<LoginCheckFilter> registrationBean = new FilterRegistrationBean<>();
        registrationBean.setFilter(new LoginCheckFilter());
        registrationBean.addUrlPatterns("/*");
        return registrationBean;
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/staticFile/**")
                .addResourceLocations("file:///D:/BaiduNetdiskDownload/image/");
    }


}
