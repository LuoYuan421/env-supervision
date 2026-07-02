import { createRouter, createWebHashHistory } from "vue-router"
import Login from "../views/Login.vue"
import Layout from "../views/Layout.vue"
import Welcome from "../views/Welcome.vue"
import FeedbackList from "../views/FeedbackList.vue"
import DataDetails from "../views/DataDetails.vue"
import AssignFeedback from "../views/AssignFeedback.vue"
import ProvinceItemTotalStatis from "../views/ProvinceItemTotalStatis.vue"
import AqiDistributeTotalStatis from "../views/AqiDistributeTotalStatis.vue"
import AqiTrendTotalStatis from "../views/AqiTrendTotalStatis.vue"
import OtherTotalStatis from "../views/OtherTotalStatis.vue"

const routes = [
  {
    path: "/",
    redirect: "/login",
  },
  {
    path: "/login",
    name: "Login",
    component: Login,
  },
  {
    path: "/index",
    component: Layout,
    redirect: "/index/welcome",
    children: [
      {
        path: "welcome",
        name: "Welcome",
        component: Welcome,
      },
      {
        path: "feedbackList",
        name: "FeedbackList",
        component: FeedbackList,
      },
      {
        path: "dataDetails",
        name: "DataDetails",
        component: DataDetails,
      },
      {
        path: "assignFeedback",
        name: "AssignFeedback",
        component: AssignFeedback,
      },
      {
        path: "provinceItemTotalStatis",
        component: ProvinceItemTotalStatis,
      },
      {
        path: "aqiDistributeTotalStatis",
        component: AqiDistributeTotalStatis,
      },
      {
        path: "aqiTrendTotalStatis",
        component: AqiTrendTotalStatis,
      },
      {
        path: "otherTotalStatis",
        component: OtherTotalStatis,
      },
    ],
  },
]

const router = createRouter({
  history: createWebHashHistory(),
  routes,
})

// 路由守卫：未登录跳转登录页
router.beforeEach((to, from, next) => {
  const admins = sessionStorage.getItem("admins")
  if (to.path !== "/" && to.path !== "/login" && admins == null) {
    next("/login")
    return
  }
  next()
})

export default router
