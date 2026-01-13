package com.hand.demo.api. controller.v1;

import com.hand.demo.app.service.UserService;
import com. hand.demo.domain.entity. User;
import io.choerodon.core.domain.Page;
import io.choerodon.core. iam.ResourceLevel;
import io.choerodon.mybatis.pagehelper.annotation.SortDefault;
import io.choerodon.mybatis.pagehelper.domain.PageRequest;
import io. choerodon.mybatis.pagehelper.domain. Sort;
import io.choerodon.swagger.annotation.Permission;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.hzero.core.base.BaseController;
import org.hzero. core.util.Results;
import org.springframework.beans.factory.annotation. Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework. web.bind.annotation.*;
import springfox.documentation.annotations.ApiIgnore;

import javax.validation.Valid;

@Api(tags = "用户管理")
@RestController("userController. v1")
@RequestMapping("/v1/{organizationId}/users")
public class UserController extends BaseController {

    @Autowired
    private UserService userService;

    @ApiOperation(value = "用户列表")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @GetMapping
    public ResponseEntity<Page<User>> list(
            @PathVariable Long organizationId,
            User user,
            @ApiIgnore @SortDefault(value = User.FIELD_USER_ID,
                    direction = Sort.Direction.DESC) PageRequest pageRequest) {
        user.setTenantId(organizationId);
        Page<User> list = userService.listUsers(user, pageRequest);
        return Results.success(list);
    }

    @ApiOperation(value = "用户详情")
    @Permission(level = ResourceLevel. ORGANIZATION)
    @GetMapping("/{userId}")
    public ResponseEntity<User> detail(
            @PathVariable Long organizationId,
            @PathVariable Long userId) {
        User user = userService.getUser(userId);
        return Results.success(user);
    }

    @ApiOperation(value = "创建用户")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @PostMapping
    public ResponseEntity<User> create(
            @PathVariable Long organizationId,
            @RequestBody @Valid User user) {
        user.setTenantId(organizationId);
        validObject(user);
        userService.createUser(user);
        return Results.success(user);
    }

    @ApiOperation(value = "更新用户")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @PutMapping
    public ResponseEntity<User> update(
            @PathVariable Long organizationId,
            @RequestBody @Valid User user) {
        user.setTenantId(organizationId);
        validObject(user);
        userService.updateUser(user);
        return Results.success(user);
    }

    @ApiOperation(value = "删除用户")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> delete(
            @PathVariable Long organizationId,
            @PathVariable Long userId) {
        userService.deleteUser(userId);
        return Results.success();
    }
}