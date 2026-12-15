package com.lifehub.service;

import com.lifehub.dto.Result;
import com.lifehub.entity.UserInfo;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 虎哥
 * @since 2021-12-24
 */
public interface IUserInfoService extends IService<UserInfo> {

    Result saveUserInfo(UserInfo userInfo);
}
