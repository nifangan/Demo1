package cn.kgc.boot.vue.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.kgc.boot.vue.entity.User;
import cn.kgc.boot.vue.service.UserService;
import cn.kgc.boot.vue.mapper.UserMapper;
import org.springframework.stereotype.Service;

/**
 * @author mengshun
 * @description 针对表【user】的数据库操作Service实现
 * @createDate 2025-09-08 16:21:15
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User>
        implements UserService{

}
