package cn.kgc.boot.vue.controller;

import cn.kgc.boot.vue.entity.Student;
import cn.kgc.boot.vue.response.ResponseResult;
import cn.kgc.boot.vue.service.StudentService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("student")
@CrossOrigin
public class StudentController {

    @Resource
    private StudentService studentService;

    // 学生分页查询 /student/page
    @RequestMapping("page")
    public ResponseResult studentPage(Integer page, Integer size) {
        Page<Student> studentPage = new Page<>(page, size);
        studentService.page(studentPage);

        ResponseResult responseResult = new ResponseResult();
        responseResult.setData(studentPage.getRecords());
        responseResult.setCode(200);
        responseResult.setCount(studentPage.getTotal()); // 前端接收总记录数的字段
        return responseResult;
    }

    // 批量删除学生 /student/delete
    @RequestMapping("delete")
    public ResponseResult deleteStudents(@RequestBody List<Integer> ids) {
        ResponseResult responseResult = new ResponseResult();
        try {
            studentService.removeByIds(ids);
            responseResult.setCode(200);
            responseResult.setMessage("删除成功");
        } catch (Exception e) {
            e.printStackTrace();
            responseResult.setCode(500);
            responseResult.setMessage("删除失败");
        }
        return responseResult;
    }

    // 新增学生 /student/save
    @PostMapping("save")
    public ResponseResult saveStudent(@RequestBody Student student) {
        ResponseResult responseResult = new ResponseResult();
        try {
            boolean isSuccess = studentService.save(student);
            responseResult.setCode(isSuccess ? 200 : 500);
            responseResult.setMessage(isSuccess ? "新增成功" : "新增失败");
        } catch (Exception e) {
            e.printStackTrace();
            responseResult.setCode(500);
            responseResult.setMessage("新增异常");
        }
        return responseResult;
    }

    // 更新学生 /student/update
    @PutMapping("update")
    public ResponseResult updateStudent(@RequestBody Student student) {
        ResponseResult responseResult = new ResponseResult();
        try {
            boolean isSuccess = studentService.updateById(student);
            responseResult.setCode(isSuccess ? 200 : 500);
            responseResult.setMessage(isSuccess ? "更新成功" : "更新失败");
        } catch (Exception e) {
            e.printStackTrace();
            responseResult.setCode(500);
            responseResult.setMessage("更新异常");
        }
        return responseResult;
    }
}