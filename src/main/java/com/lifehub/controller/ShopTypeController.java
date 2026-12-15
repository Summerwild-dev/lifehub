package com.lifehub.controller;


import com.lifehub.dto.Result;
import com.lifehub.entity.ShopType;
import com.lifehub.service.IShopTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author 虎哥
 * @since 2021-12-22
 */
@RestController
@RequestMapping("/shop-type")
public class ShopTypeController {

    @Autowired
    private IShopTypeService typeService;

    @GetMapping("list")
    public Result queryTypeList() {


        return typeService.shopTypeList();
    }
}
