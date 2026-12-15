package com.lifehub.service;

import com.lifehub.dto.Result;
import com.lifehub.entity.Blog;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 虎哥
 * @since 2021-12-22
 */
public interface IBlogService extends IService<Blog> {

    Result queryHotBlog(Integer current);

    Result queryBlog(Long id);


    Result likeBlog(Long id);

    Result blogLikes(Long id);

    Result saveBlogs(Blog blog);

    Result pushBlog(Integer offset, Long lastId);
}
