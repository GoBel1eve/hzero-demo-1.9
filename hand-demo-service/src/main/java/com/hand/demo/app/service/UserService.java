package com.hand.demo.app.service;

import com.hand.demo.domain.entity.User;
import io.choerodon.core.domain.Page;
import io.choerodon.mybatis.pagehelper.domain.PageRequest;
import org.springframework.stereotype.Service;

public interface UserService {

    /**
     * 分页查询用户列表
     */
    Page<User> listUsers(User user, PageRequest pageRequest);

    /**
     * 查询用户详情
     */
    User getUser(Long userId);

    /**
     * 创建用户
     */
    User createUser(User user);

    /**
     * 更新用户
     */
    User updateUser(User user);

    /**
     * 删除用户
     */
    void deleteUser(Long userId);
}