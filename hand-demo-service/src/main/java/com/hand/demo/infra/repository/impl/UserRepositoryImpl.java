package com.hand.demo.infra.repository.impl;

import com.hand.demo.domain. entity.User;
import com. hand.demo.domain.repository. UserRepository;
import com.hand.demo.infra.mapper. UserMapper;
import io.choerodon.core.domain.Page;
import io.choerodon.mybatis.pagehelper.PageHelper;
import io.choerodon.mybatis.pagehelper. domain.PageRequest;
import org.hzero.mybatis. base.impl.BaseRepositoryImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class UserRepositoryImpl extends BaseRepositoryImpl<User> implements UserRepository {

    @Autowired
    private UserMapper userMapper;

    @Override
    public List<User> selectUsers(User user, PageRequest pageRequest) {
        return PageHelper. doPageAndSort(pageRequest, () -> userMapper.select(user));
    }
}