import { createRouter, createWebHistory } from 'vue-router'

import Layout from '@/views/Layout/index.vue'
import Login from '@/views/Login/index.vue'
import Sign from '@/views/Sign/index.vue'
import Teacher from '@/views/Teacher/index.vue'
import Home from '@/views/Home/index.vue'
import CourseInfo from '@/views/courseInfo/index.vue'
import HomeworkList from '@/views/courseInfo/components/homeworkList.vue'

import courseList from '@/views/Home/components/courseList.vue'
import UserInfo from '@/views/Home/components/userInfo.vue'

import LookHomework from '@/views/Student/components/LookHomework.vue'
import Student from '@/views/Student/index.vue'
import HomeworkDetail from '@/views/courseInfo/components/homeworkDetail.vue'

import CourseInfoTeacher from '@/views/courseInfoTeacher/index.vue'
import HomeworkListTeacher from '@/views/courseInfoTeacher/components/homeworkListTeacher.vue'
import AddHomework from '@/views/courseInfoTeacher/components/addArticle.vue'
import MarkingList from '@/views/courseInfoTeacher/components/markingList.vue'
import MarkingDetail from '@/views/courseInfoTeacher/components/markingDetail.vue'
import ManageStu from '@/views/courseInfoTeacher/components/manageStu.vue'

//账号管理
import User from '@/views/User/index.vue'
import info from '@/views/User/components/userInfo.vue'
import FaceImage from '@/views/User/components/faceImage.vue'
import nineVue from '@/views/Home/components/nine.vue'
import PwdChange from '@/views/User/components/pwdManage.vue'


//Tea发布任务相关
import TaskManage from '@/views/TaskTeacher/index.vue'
import AddSignIn from '@/views/TaskTeacher/components/taskSignIn.vue'
import TaskTeaList from '@/views/TaskTeacher/components/taskList.vue'
import TaskTeaListDetail from '@/views/TaskTeacher/components/taskSignInItemDetail.vue'


//stu
import TaskStuList from '@/views/Task/components/taskList.vue'

//chapter
import chapterDemoVue from '@/views/Home/components/chapterDemo.vue'
import chapterTreeDemoVue from '@/views/Home/components/chapterTreeDemo.vue'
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
          path: '/sign',
          component:Sign
        },
        //首页
        {
          path: '/home',
          component: Home,
          redirect:'/courseList',
          children: [
            {
              path: '/',
              component:courseList
            },
            {
              path: '/courseList',
              component:courseList
            },
            {
              path: '/userInfo',
              component:UserInfo
            },
            {
              path: '/nine',
              component:nineVue
            },
            {
              path: '/chapter',
              component:chapterDemoVue
            },
            {
              path: '/chapterTree',
              component:chapterTreeDemoVue
            },

            {
              path: '/user',
              component: User,
              children: [

                {
                  path: '',
                  component:info
                },
                {
                  path: '/info',
                  component:info
                },
                {
                  path: '/faceImage',
                  component:FaceImage
                },
                {
                  path: '/pwdChange',
                  component:PwdChange
                }

                
              ]
            },
          ]
        },
        //正常的学生页面
        {
          path: '/courseInfo/:id',
          component: CourseInfo,
          children: [

            {
              path: '',
              component:HomeworkList
          },
            {
              path: '/homeworkList/:id',
              component:HomeworkList
            },
            {
              path: '/taskStuList/:id',
              component:TaskStuList
            }
            
            
          ]
        },
        // 老师页面
        {
          path: '/courseInfoTeacher/:id',
          component: CourseInfoTeacher,
          children: [
            {
              path: '/homeworkListTeacher/:id',
              component:HomeworkListTeacher
            },
            {
              path: '',
              component:HomeworkListTeacher
            },
            {

              path: '/manageStu/:id',
              component:ManageStu
            },
            {

              path: '/taskTea/:id',
              component: TaskManage,
            
              children: [
              
                
                {
                  path: '/addSignIn/:id',//换course_id会报错不知道为啥
                  component:AddSignIn
                },
                {
                  path: '/taskTeaList/:id',
                  component:TaskTeaList
                },
                {
                  path: '/taskTeaListDetail/:id/:task_id/:code',
                  component:TaskTeaListDetail
                }
              ]
              
            },

          ]
          
        },
        //addHomework
        {
          path: '/addHomework/:id',
          component:AddHomework
          
        },
        // 改作业
        {
          path: '/marking/:course_id/:homework_id',
          component:MarkingList
        },
        {
          path: '/person/:person_id/course/:course_id/homework/:homework_id',
          name: 'homework-Detail',
          component:HomeworkDetail
        },
        {
          path: '/markingDetail/:person_id/:course_id/:homework_id',
          name: 'marking-detail',
          component:MarkingDetail
        },
        {
          path: '/teacher',
          component: Teacher,
          children: [
            {
              path: '/addHomework',
             
            },
            {
              path: '',
              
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
