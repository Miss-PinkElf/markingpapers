import { createRouter, createWebHistory } from 'vue-router'

import Layout from '@/views/Layout/index.vue'
import Login from '@/views/Login/index.vue'
import Teacher from '@/views/Teacher/index.vue'
import addHomework from '@/views/Teacher/components/CreateHomeWork.vue'
import LookHomework from '@/views/Student/components/LookHomework.vue'
import Student from '@/views/Student/index.vue'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
      component: Layout,
      children: [

        {
          path: '/login',
          component:Login
        },
        {
          path: '/teacher',
          component: Teacher,
          children: [
            {
              path: '/addHomework',
              component:addHomework
            },
            {
              path: '',
              component:addHomework
           } 
          ]
          
        },
        {
          path: 'stu',
          component: Student,
          children: [
            {
              path: 'lookHomework',
              component:LookHomework
            }

          ]
        }




      ]
    }


  ]
})

export default router
