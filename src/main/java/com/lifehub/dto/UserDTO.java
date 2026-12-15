package com.lifehub.dto;

import com.lifehub.entity.User;
import lombok.Data;

@Data
public class UserDTO  {
    private Long id;
    private String nickName;
    private String icon;
}
