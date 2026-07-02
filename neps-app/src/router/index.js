import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  {
    path: '/',
    redirect: '/login'
  },
  {
    path: '/login',
    name: 'Login',
    component: () => import('../views/Login.vue')
  },
  {
    path: '/register',
    name: 'Register',
    component: () => import('../views/Register.vue')
  },
  {
    path: '/selectGrid',
    name: 'SelectGrid',
    component: () => import('../views/SelectGrid.vue')
  },
  {
    path: '/selectAqi',
    name: 'SelectAqi',
    component: () => import('../views/SelectAqi.vue')
  },
  {
    path: '/feedbackList',
    name: 'FeedbackList',
    component: () => import('../views/FeedbackList.vue')
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router
