package com.hand.demo.domain.repository;

import com.hand.demo.domain.entity.User;
import io.choerodon.mybatis.pagehelper.domain.PageRequest;
import org.hzero.mybatis.base.BaseRepository;

import java.util. List;

public interface UserRepository extends BaseRepository<User> {

    /**
     * 分页查询用户
     */
    List<User> selectUsers(User user, PageRequest pageRequest);
}