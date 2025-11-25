<script>
import { registerUser } from "@/api/user";

export default {
  name: "RegisterView",
  data() {
    return {
      formLabelWidth: '80px',
      form: {
        username: '',
        password: '',
      },
      rules: {
        username: [
          { required: true, message: '请输入用户名', trigger: 'blur' },
          { min: 3, message: '用户名长度不能少于3位', trigger: 'blur' }
        ],
        password: [
          { required: true, message: '请输入密码', trigger: 'blur' },
          { min: 6, message: '密码长度不能少于6位', trigger: 'blur' }
        ]
      }
    }
  },
  methods: {
    onSubmit() {
      this.$refs.form.validate(valid => {
        if (valid) {
          registerUser(this.form).then(() => {
            this.$message.success('注册成功，请登录');
            this.$router.push('/login');
          }).catch(error => {
            this.$message.error('注册失败：' + (error.response?.data?.msg || error.message));
          });
        }
      });
    }
  }
}
</script>

<template>
  <div id="container">
    <h2>注册</h2>
    <el-form :model="form" :rules="rules" ref="form">
      <el-form-item label="用户名" :label-width="formLabelWidth" prop="username">
        <el-input v-model="form.username" autocomplete="off"></el-input>
      </el-form-item>
      <el-form-item label="密码" :label-width="formLabelWidth" prop="password">
        <el-input type="password" v-model="form.password" autocomplete="off"></el-input>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="onSubmit">立即注册</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>

<style scoped>
#container {
  width: 450px;
  height: 350px;
  box-shadow: 0 0 15px #ccc;
  margin: 100px auto;
  color: #42b983;
  padding: 20px;
  border-radius: 15px;
}
h2{
  margin-bottom: 70px;
}
</style>