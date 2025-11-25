<script>
export default {
  name: "HomeView",
  methods: {
    logout() {
      this.$confirm('确定要退出登录吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        // 清除token
        localStorage.removeItem('token');
        // 重定向到登录页
        this.$router.push('/login');
        // 显示成功消息
        this.$message.success('退出登录成功');
      }).catch(() => {
        // 取消退出，不做任何操作
      });
    }
  }
}
</script>

<template>
  <div id="container">
    <div class="header">
      <h2>欢迎使用学生信息管理系统</h2>
      <el-button type="danger" @click="logout" size="small">退出登录</el-button>
    </div>
    <nav>
      <router-link to="/home/user">用户管理</router-link>
      |
      <router-link to="/home/student">学生管理</router-link>
    </nav>
    <hr>
    <!--      二级路由出口-->
    <router-view></router-view>
  </div>
</template>

<style scoped>
nav {
  padding: 30px;
}

nav a {
  font-weight: bold;
  color: #2c3e50;
}

nav a.router-link-exact-active {
  color: #42b983;
}

h2 {
  background-color: #42b983;
  margin: 0;
  padding: 15px 20px;
}

.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  background-color: #42b983;
  padding: 0 20px;
  height: 60px;
}

.header h2 {
  margin: 0;
  padding: 0;
  color: white;
}
</style>