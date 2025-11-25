<script>
import { studentPage, removeStudents, saveStudent, updateStudent } from "@/api/student";

export default {
  name: "StudentView",
  data() {
    return {
      tableData: [],     // 学生列表数据
      total: 0,          // 总记录数
      page: 1,           // 当前页码
      size: 10,          // 每页条数
      multipleSelection: [], // 批量选择的学生
      dialogVisible: false,  // 弹窗显隐
      form: { // 表单数据（与数据库字段一一对应）
        id: null,
        stuNo: "",
        stuName: "",
        sex: "",
        age: null,
        clazz: "",
        tel: ""
      },
      isAdd: false, // 标记“新增”或“编辑”，true为新增
    }
  },
  methods: {
    // 点击“新增”
    handleAdd() {
      this.isAdd = true;
      this.dialogVisible = true;
      this.form = {id: null, stuNo: "", stuName: "", sex: "", age: null, clazz: "", tel: ""};
    },
    // 点击“编辑”：回显数据并打开弹窗
    handleEdit(index, row) {
      this.isAdd = false;
      this.dialogVisible = true;
      this.form = { ...row };
    },
    // 单个删除
    handleDelete(index, row) {
      this.$confirm('确定要删除该学生吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        removeStudents([row.id]).then(() => {
          this.$message.success('删除成功');
          this.getStudentList();
        }).catch(error => {
          this.$message.error('删除失败：' + error.message);
        });
      });
    },
    // 监听表格选择变化（批量删除用）
    handleSelectionChange(val) {
      this.multipleSelection = val;
    },
    // 批量删除
    batchDelete() {
      if (this.multipleSelection.length === 0) {
        this.$message.warning('请选择要删除的学生');
        return;
      }
      const ids = this.multipleSelection.map(item => item.id);
      removeStudents(ids).then(() => {
        this.$message.success('批量删除成功');
        this.getStudentList();
      }).catch(error => {
        this.$message.error('批量删除失败：' + error.message);
      });
    },
    // 每页条数变化
    handleSizeChange(val) {
      this.size = val;
      this.getStudentList();
    },
    // 当前页码变化
    handleCurrentChange(val) {
      this.page = val;
      this.getStudentList();
    },
    // 获取学生列表（分页）
    getStudentList() {
      studentPage(this.page, this.size).then(response => {
        this.tableData = response.data.data;
        this.total = response.data.count; // 对应后端返回的总记录数字段
      }).catch(error => {
        this.$message.error('获取学生列表失败：' + error.message);
      });
    },
    // 关闭弹窗
    handleDialogClose() {
      this.dialogVisible = false;
      this.form = {id: null, stuNo: "", stuName: "", sex: "", age: null, clazz: "", tel: ""};
      this.isAdd = false;
    },
    // 提交表单（区分新增/编辑）
    handleSubmit() {
      if (this.isAdd) {
        // 新增逻辑
        saveStudent(this.form).then(() => {
          this.$message.success('新增成功');
          this.dialogVisible = false;
          this.getStudentList();
        }).catch(error => {
          this.$message.error('新增失败：' + error.message);
        });
      } else {
        // 编辑逻辑
        updateStudent(this.form).then(() => {
          this.$message.success('编辑成功');
          this.dialogVisible = false;
          this.getStudentList();
        }).catch(error => {
          this.$message.error('编辑失败：' + error.message);
        });
      }
    }
  },
  created() {
    this.getStudentList(); // 页面创建时加载列表
  }
}
</script>

<template>
  <div id="container">
    <!-- 操作按钮 -->
    <div id="btn-header">
      <el-button type="primary" plain size="small" @click="handleAdd">新增</el-button>
      <el-button type="success" plain size="small" @click="batchDelete">批量删除</el-button>
    </div>

    <!-- 学生列表表格 -->
    <el-table
        stripe
        :data="tableData"
        @selection-change="handleSelectionChange"
        style="width: 100%">
      <el-table-column type="selection" width="55"></el-table-column>
      <el-table-column prop="stuNo" label="学号" width="120"></el-table-column>
      <el-table-column prop="stuName" label="学生姓名" width="120"></el-table-column>
      <el-table-column prop="sex" label="性别" width="80"></el-table-column>
      <el-table-column prop="age" label="年龄" width="80"></el-table-column>
      <el-table-column prop="clazz" label="班级" width="100"></el-table-column>
      <el-table-column prop="tel" label="联系方式" width="150"></el-table-column>
      <el-table-column label="操作" width="180">
        <template slot-scope="scope">
          <el-button size="mini" @click="handleEdit(scope.$index, scope.row)">编辑</el-button>
          <el-button size="mini" type="danger" @click="handleDelete(scope.$index, scope.row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 分页组件 -->
    <div id="pagination">
      <el-pagination
          :page-sizes="[10, 20, 50, 100]"
          :page-size="size"
          :current-page="page"
          :total="total"
          layout="total, sizes, prev, pager, next, jumper"
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange">
      </el-pagination>
    </div>

    <!-- 新增/编辑弹窗 -->
    <el-dialog :title="isAdd ? '新增学生信息' : '编辑学生信息'" :visible.sync="dialogVisible" width="500px">
      <el-form :model="form" label-width="100px">
        <el-form-item label="学号">
          <el-input v-model="form.stuNo" :disabled="!isAdd"></el-input> <!-- 新增时可编辑学号，编辑时不可编辑 -->
        </el-form-item>
        <el-form-item label="姓名">
          <el-input v-model="form.stuName"></el-input>
        </el-form-item>
        <el-form-item label="性别">
          <el-select v-model="form.sex" placeholder="请选择">
            <el-option label="男" value="男"></el-option>
            <el-option label="女" value="女"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="年龄">
          <el-input type="number" v-model="form.age"></el-input>
        </el-form-item>
        <el-form-item label="班级">
          <el-input v-model="form.clazz"></el-input>
        </el-form-item>
        <el-form-item label="联系方式">
          <el-input v-model="form.tel"></el-input>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="handleDialogClose">取消</el-button>
        <el-button type="primary" @click="handleSubmit">确定</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<style scoped>
#container {
  padding: 20px;
}

#btn-header {
  text-align: left;
  margin: 15px 0 10px;
}

#pagination {
  margin-top: 15px;
  text-align: right;
}
</style>