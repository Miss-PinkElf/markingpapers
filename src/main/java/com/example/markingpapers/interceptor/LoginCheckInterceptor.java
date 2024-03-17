package com.example.markingpapers.interceptor;

import com.alibaba.fastjson.JSONObject;

import com.example.markingpapers.pojo.Result;
import com.example.markingpapers.utils.JwtUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import java.util.Enumeration;

@Slf4j
@Component
public class LoginCheckInterceptor implements HandlerInterceptor {

    @Override//目标资源运行前 之前 true 放行
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {


     /*   response.setHeader("Access-Control-Allow-Origin", "http://127.0.0.1:5173");
        response.setHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        response.setHeader("Access-Control-Allow-Headers", "*");
        response.setHeader("Access-Control-Allow-Credentials", "true");
*/

        //还是用预检
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            System.out.println("拦截器中 预检 op");
            response.setStatus(HttpServletResponse.SC_OK);//
            return true;
        }

        System.out.println("prehandle -----");
/*
        Enumeration<String> headerNames = request.getHeaderNames();
        while (headerNames.hasMoreElements()) {
            String headerName = headerNames.nextElement();
            log.info(headerName + ": " + request.getHeader(headerName));
        }*/
        //获取请求的url
        String url =request.getRequestURI().toString();
        log.info("请求的url{}",url);
//        判断url是否包含login
        if(url.contains("Login")||url.contains("staticFile")||url.contains("sign")||url.contains("queryPerson")||url.contains("sendEmailCode"))
        {
            log.info("登录操作 放行");
            return true;
        }
        String token=request.getHeader("token");
        /*String token=null;

        String authHeader = request.getHeader("Authorization");
        System.out.println("authHeader : "+authHeader);
        if(authHeader==null)
            return true;
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
           token = authHeader.substring(7); // 提取实际的 Token
            // 进行 Token 验证...// 如果验证失败，可以通过 response 发送错误响应
        }*/
//        获取token

        System.out.println("token : "+token);
//        判断token是否存在
        if(!StringUtils.hasLength(token))
        {
            log.info("请求头 token为空 返回未登录信息");
            Result error =  Result.error("NOT_LOGIN");
            //手动将对象转化为json   fastjson
            String notLogin= JSONObject.toJSONString(error);
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            //响应给浏览器
            response.getWriter().write(notLogin);
            return false;
        }

//        判断是否合法


            JwtUtils.parseJWT(token);


//        放行
        log.info("令牌合法  放行");
        return true;


    }

    @Override//目标资源方法 运行后运行
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {
        System.out.println("posthandle ----");
    }

    @Override//视图渲染完毕后运行 最后运行
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        System.out.println("afterhandle ------");
    }
}
