package com.hand.demo.app.service.impl;

import com.hand.demo.app.service.UserService;
import com.hand.demo.domain. entity.User;
import com. hand.demo.domain.repository. UserRepository;
import io.choerodon.core.domain.Page;
import io.choerodon.core.exception.CommonException;
import io. choerodon.mybatis.pagehelper.PageHelper;
import io.choerodon.mybatis.pagehelper.domain.PageRequest;
import org.springframework.beans.factory.annotation. Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public Page<User> listUsers(User user, PageRequest pageRequest) {
        return PageHelper.doPageAndSort(pageRequest,
                () -> userRepository.selectUsers(user, pageRequest));
    }

    @Override
    public User getUser(Long userId) {
        User user = userRepository.selectByPrimaryKey(userId);
        if (user == null) {
            throw new CommonException("error.user.not.exist");
        }
        return user;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public User createUser(User user) {
        userRepository.insertSelective(user);
        return user;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public User updateUser(User user) {
        userRepository.updateByPrimaryKeySelective(user);
        return user;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteUser(Long userId) {
        userRepository.deleteByPrimaryKey(userId);
    }
}