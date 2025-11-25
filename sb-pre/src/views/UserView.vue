<script>
import { getUserList, addOrUpdateUser, removeUsers, userPage } from "@/api/user";

export default {
  name: "UserView",
  data() {
    return {
      formLabelWidth: '80px',
      title: '新增',
      dialogFormVisible: false,
      form: {
        id: '',
        username: '',
        nickname: '',
        age: '',
        email: ''
      },
      tableData: [],
      total: 0,
      page: 1,
      size: 100,
      multipleSelection: []
    }
  },
  methods: {
    handleEdit(index, row) {
      this.title = '编辑';
      this.dialogFormVisible = true;
      this.form = {...row}; // 深拷贝避免直接修改原数据
    },
    handleDelete(index, row) {
      this.$confirm('确定要删除该用户吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        removeUsers([row.id]).then(() => {
          this.$message.success('删除成功');
          this.getUserList(); // 重新获取列表
        }).catch(error => {
          this.$message.error('删除失败：' + error.message);
        });
      });
    },
    handleSelectionChange(val) {
      this.multipleSelection = val;
    },
    batchDelete() {
      if (this.multipleSelection.length === 0) {
        this.$message.warning('请选择要删除的用户');
        return;
      }
      const ids = this.multipleSelection.map(item => item.id);
      removeUsers(ids).then(() => {
        this.$message.success('批量删除成功');
        this.getUserList();
      }).catch(error => {
        this.$message.error('批量删除失败：' + error.message);
      });
    },
    onSubmit() {
      addOrUpdateUser(this.form).then(() => {
        this.dialogFormVisible = false;
        this.$message.success('操作成功');
        this.getUserList();
      }).catch(error => {
        this.$message.error('操作失败：' + error.message);
      });
    },
    clearInfo() {
      this.title = '新增';
      this.form = {
        id: '',
        username: '',
        nickname: '',
        age: '',
        email: ''
      };
    },
    handleSizeChange(val) {
      this.size = val;
      this.getUserList();
    },
    handleCurrentChange(val) {
      this.page = val;
      this.getUserList();
    },
    getUserList() {
      userPage(this.page, this.size).then(response => {
        this.tableData = response.data.data;
        this.total = response.data.total;
      }).catch(error => {
        this.$message.error('获取用户列表失败：' + error.message);
      });
    }
  },
  created() {
    this.getUserList();
  }
}
</script>

<template>
  <div id="container">
    <div id="btn-header">
      <el-button type="primary" plain size="small" @click="dialogFormVisible=true">新增</el-button>
      <el-button type="success" plain size="small" @click="batchDelete">批量删除</el-button>
    </div>
    <el-table
        stripe
        :data="tableData"
        @selection-change="handleSelectionChange"
        style="width: 100%">
      <el-table-column type="selection" width="55"></el-table-column>
      <el-table-column prop="id" label="ID"></el-table-column>
      <el-table-column prop="username" label="姓名"></el-table-column>
      <el-table-column prop="nickname" label="昵称"></el-table-column>
      <el-table-column prop="email" label="邮箱"></el-table-column>
      <el-table-column prop="age" label="年龄"></el-table-column>
      <el-table-column label="操作">
        <template slot-scope="scope">
          <el-button size="mini" @click="handleEdit(scope.$index, scope.row)">编辑</el-button>
          <el-button size="mini" type="danger" @click="handleDelete(scope.$index, scope.row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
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
    <div id="dialog">
      <el-dialog :title="title" :visible.sync="dialogFormVisible" @close="clearInfo">
        <el-form :model="form">
          <el-input type="hidden" v-model="form.id" autocomplete="off"></el-input>
          <el-form-item label="用户名" :label-width="formLabelWidth">
            <el-input v-model="form.username" autocomplete="off"></el-input>
          </el-form-item>
          <el-form-item label="昵称" :label-width="formLabelWidth">
            <el-input v-model="form.nickname" autocomplete="off"></el-input>
          </el-form-item>
          <el-form-item label="年龄" :label-width="formLabelWidth">
            <el-input v-model.number="form.age" autocomplete="off"></el-input>
          </el-form-item>
          <el-form-item label="邮箱" :label-width="formLabelWidth">
            <el-input v-model="form.email" autocomplete="off"></el-input>
          </el-form-item>
        </el-form>
        <div slot="footer" class="dialog-footer">
          <el-button @click="dialogFormVisible = false">取 消</el-button>
          <el-button type="primary" @click="onSubmit">确 定</el-button>
        </div>
      </el-dialog>
    </div>
  </div>
</template>

<style scoped>
#btn-header {
  text-align: left;
  margin-bottom: 10px;
  margin-top: 15px;
}

#container {
  padding: 20px;
}

#pagination {
  margin-top: 15px;
}

#dialog {
  text-align: left;
}
</style>