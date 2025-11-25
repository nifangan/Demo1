import Vue from 'vue'
import VueRouter from 'vue-router'

Vue.use(VueRouter)

const routes = [
  {
    path: '/home',
    redirect: "/home/user",
    name: 'home',
    component: () => import('@/views/HomeView.vue'),
    children: [
      {
        path: 'student',
        name: 'student',
        component: () => import('@/views/StudentView.vue')
      },
      {
        path: 'user',
        name: 'user',
        component: () => import('@/views/UserView.vue')
      }
    ]
  },
  {
    path: '/login',
    name: 'login',
    component: () => import('@/views/LoginView.vue')
  },
  {
    path: '/register',
    name: 'register',
    component: () => import('@/views/RegisterView.vue')
  },
  {
    path: '/',
    redirect: '/login'
  }
]

const router = new VueRouter({
  routes
})

// 路由守卫：权限控制
router.beforeEach((to, from, next) => {
  const token = localStorage.getItem('token');
  // 非登录/注册页且无token，跳转登录页
  if (!token && to.path !== '/login' && to.path !== '/register') {
    next('/login');
  } else {
    next();
  }
});

export default router