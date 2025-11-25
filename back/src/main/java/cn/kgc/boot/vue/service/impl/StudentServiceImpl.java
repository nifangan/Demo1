package cn.kgc.boot.vue.service.impl;

import cn.kgc.boot.vue.entity.Student;
import cn.kgc.boot.vue.mapper.StudentMapper;
import cn.kgc.boot.vue.service.StudentService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class StudentServiceImpl extends ServiceImpl<StudentMapper, Student> implements StudentService {
}