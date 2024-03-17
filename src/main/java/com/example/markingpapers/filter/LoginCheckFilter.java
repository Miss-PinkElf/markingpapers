package com.example.markingpapers.filter;

import com.alibaba.fastjson.JSONObject;
import com.example.markingpapers.pojo.Result;
import com.example.markingpapers.utils.JwtUtils;
import com.fasterxml.jackson.databind.util.JSONPObject;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.io.IOException;
@Slf4j
//@Component
@WebFilter(urlPatterns = "/*")
public class LoginCheckFilter implements Filter {
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        log.info("LoginFilter 初始化");
        Filter.super.init(filterConfig);
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {


        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;

        // 获取请求的IP地址
        String ipAddress = request.getHeader("X-FORWARDED-FOR");
        if (ipAddress == null) {
            ipAddress = request.getRemoteAddr();
        }
        System.out.println("Request IP Address: " + ipAddress);

        // 设置CORS相关的响应头
        response.setHeader("Access-Control-Allow-Origin", "http://ineb99.natappfree.cc");
        response.setHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        response.setHeader("Access-Control-Allow-Headers", "*");
        response.setHeader("Access-Control-Allow-Credentials", "true");

        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            System.out.println("过滤器中 预检op");
            response.setStatus(HttpServletResponse.SC_OK);
            System.out.println("返回可以跨域");
            //filterChain.doFilter(servletRequest, servletResponse);
        } else {
            //获取请求url
            String url = request.getRequestURI().toString();
            log.info("请求的url{}", url);
            if (url.contains("Login")||url.contains("staticFile")||url.contains("sign")||url.contains("queryPerson")||url.contains("sendEmailCode")) {
                log.info("包含login 放行");
                filterChain.doFilter(servletRequest, servletResponse);
                return;
            }
            String token = request.getHeader("token");
            log.info("token is {}", token);
            if (token == null || token.length() == 0) {
                log.info("token is null");
                Result error = Result.error("NOT_LOGIN");
                //将对象转换位json 发送给前端
                String notLogin = JSONObject.toJSONString(error);
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.getWriter().write(notLogin);
                return;
            }


            JwtUtils.parseJWT(token);//交给全局异常处理器处理

            //如果没有问题就方向
            log.info("jwt token 没有问题 放行");
            filterChain.doFilter(servletRequest, servletResponse);


        }
    }

    @Override
    public void destroy() {
        Filter.super.destroy();
    }
}
