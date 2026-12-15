package com.lifehub.Interceptor;


import com.lifehub.dto.UserDTO;
import com.lifehub.utils.UserHolder;
import org.springframework.web.servlet.HandlerInterceptor;


import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import static net.sf.jsqlparser.util.validation.metadata.NamedObject.user;


public class LoginInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

        UserDTO user = UserHolder.getUser();
        if (user== null){
            response.setStatus(401);
            return false;
        }
        return true;

    }
}
