import { createRouter, createWebHashHistory } from 'vue-router'

const routes = [
  { path: '/', redirect: '/login' },
  { path: '/login', name: 'Login', component: () => import('../views/Login.vue') },
  { path: '/taskList', name: 'TaskList', component: () => import('../views/TaskList.vue') },
  { path: '/taskDetail', name: 'TaskDetail', component: () => import('../views/TaskDetail.vue') },
]

const router = createRouter({
  history: createWebHashHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  const member = sessionStorage.getItem('gridMember')
  if (to.path !== '/' && to.path !== '/login' && !member) {
    next('/login')
    return
  }
  next()
})

export default router
