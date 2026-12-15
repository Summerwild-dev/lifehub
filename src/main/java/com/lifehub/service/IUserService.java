package com.lifehub.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.lifehub.dto.LoginFormDTO;
import com.lifehub.dto.Result;
import com.lifehub.dto.UserDTO;
import com.lifehub.entity.User;

import javax.servlet.http.HttpSession;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 虎哥
 * @since 2021-12-22
 */
public interface IUserService extends IService<User> {

    Result sendCode(String phone, HttpSession session);

    Result login(LoginFormDTO loginForm, HttpSession session);


    UserDTO getUser();

    Result sign();

    Result signCount();

    Result logout(String token);
}
