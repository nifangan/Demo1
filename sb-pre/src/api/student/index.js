import instance from "@/request";

// 分页查询学生列表
export const studentPage = (page, size) => instance.get('/student/page', {
    params: { page, size }
})

// 批量删除学生
export const removeStudents = (ids) => instance.post('/student/delete', ids)

// 新增学生
export const saveStudent = (student) => instance.post('/student/save', student)

// 更新学生信息
export const updateStudent = (student) => instance.put('/student/update', student)