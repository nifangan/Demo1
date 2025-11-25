<script>
import { login } from "@/api/user";

export default {
  name: "LoginView",
  data() {
    return {
      formLabelWidth: '80px',
      form: {
        username: '',
        password: '',
      },
      rules: {
        username: [
          { required: true, message: '请输入用户名', trigger: 'blur' }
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
          login(this.form).then(response => {
            localStorage.setItem('token', response.data.token);
            this.$message.success('登录成功');
            this.$router.push('/home');
          }).catch(error => {
            this.$message.error('登录失败：' + (error.response?.data?.msg || error.message));
          });
        }
      });
    }
  }
}
</script>

<template>
  <div id="container">
    <h2>登录</h2>
    <el-form :model="form" :rules="rules" ref="form">
      <el-form-item label="用户名" :label-width="formLabelWidth" prop="username">
        <el-input v-model="form.username" autocomplete="off"></el-input>
      </el-form-item>
      <el-form-item label="密码" :label-width="formLabelWidth" prop="password">
        <el-input type="password" v-model="form.password" autocomplete="off"></el-input>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="onSubmit">立即登录</el-button>
      </el-form-item>
    </el-form>
    <router-link to="/register">没有账号? 立即注册</router-link>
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