<script  setup>
import { onMounted, ref } from 'vue'
import { useUserStore } from '@/stores/userStore';
import { useRouter } from 'vue-router';
import { ElMessage } from 'element-plus';
import { computed,watch } from 'vue';
import { isJoinAPI, joinCourseAPI } from '@/apis/user'
import { queryCourseAPI } from '@/apis/user'
const { userInfo } = useUserStore();
const imageSrc = ref('');
const router = useRouter();
const dialogFormVisible = ref(false);
const stuInfoRef = ref(null);
const activeIndex = ref('1')
const formLabelWidth = '140px'
const joinClass = () => {
    dialogFormVisible.value = true
}
const stuInfo = ref({
    person_id: '',
    course_id: '',
    person_name: '',
    status: 0,
    course_name: ''
});

const submit_stu = async () => {
   dialogFormVisible.value = false;
  const { userInfo } = useUserStore();
  stuInfo.value.person_id = userInfo.data.id;
  stuInfo.value.person_name = userInfo.data.realName;

    console.log("stuInfo : ",stuInfo.value);
    const res = await isJoinAPI(stuInfo.value.person_id, stuInfo.value.course_id);

    if (res.data.code === 0) {
        ElMessage("已经加入，不可重复加入");
    }
    else
    {
        ElMessage("加入成功");
        await joinCourseAPI(stuInfo.value);
    }

}
const handleSelect = () => {

}
const LoginOut = () => {
  const userStore = useUserStore();
  userStore.clearUserInfo();
  router.replace({ path: '/login' });
}
const isObjectEmpty = (Obj) => {

  if (Obj === null || Obj === undefined) {
    
    return true;
  }
  return Object.keys(Obj).length === 0;
  
}
//计算属性 子组件变化，更新父组件
watch(() => userInfo.data.imgSrc, (newVal, oldVal) => {
  imageSrc.value = newVal;
});


onMounted(() => {
  //获取个人信息
  console.log('userInfo', userInfo);
  imageSrc.value = userInfo.data.imgSrc;
  console.log("imageSrc : ",imageSrc.value);
})



//加入课程

const rules = {

course_id: [
    { required: true, message: '课程id不为空', trigger: 'blur' },
    {
        validator: async (rule, value, callback) => {
            console.log("course_id : ", value);
            if (value === '')
                value = '-1';
            const res = await queryCourseAPI(value);
            if (res.data.code === 0) {
                callback(new Error("课程号不存在"));
                stuInfo.value.course_name = '';

            }
            else {
                stuInfo.value.course_name = res.data.data.course_name;
                callback();
            }
        }
    }
]
}


</script>


<template>
  <el-menu :default-active="activeIndex" 
  class="el-menu-demo" mode="horizontal" 
  :ellipsis="false" 
  @select="handleSelect">
    <el-menu-item index="0" style="width: 200px;">
      <img style="width: 200px;" src="/images/logo.png" />
    </el-menu-item>

    <div class="flex-grow" />

    <el-menu-item  v-if="isObjectEmpty(userInfo.data)"  index="0" >
        <span>未登录</span>
    </el-menu-item>

    <el-menu-item index="0" v-else >
      <el-avatar :size="70" :src=imageSrc />
      <el-sub-menu index="2" show-timeout="50">

        <template #title></template>
        <el-menu-item index="2-1" @click="$router.push({path:'/user'})">个人信息管理</el-menu-item>
        <el-menu-item index="2-2" @click="joinClass">加入班级</el-menu-item>
        <el-menu-item index="2-3" @click="$router.push({path:'/home'})">主页</el-menu-item>
        <el-menu-item index="2-3" @click="LoginOut">退出账号</el-menu-item>
        
      </el-sub-menu>

    </el-menu-item>

    
    


  </el-menu>


  <el-dialog v-model="dialogFormVisible" title="加入班级">
        <el-form :model="stuInfo" ref="stuInfoRef" :rules="rules">
            <el-form-item label="course_id" :label-width="formLabelWidth" prop="course_id">
                <el-input v-model="stuInfo.course_id" autocomplete="off" />
            </el-form-item>
            <el-form-item label="course_name" :label-width="formLabelWidth">
                <el-input v-model="stuInfo.course_name" autocomplete="off" disabled />
            </el-form-item>
        </el-form>
        <template #footer>
            <span class="dialog-footer">
                <el-button @click="dialogFormVisible = false">Cancel</el-button>
                <el-button type="primary" @click="submit_stu">
                    Confirm
                </el-button>
            </span>
        </template>
    </el-dialog>



</template>
  

  
<style>
.flex-grow {
  flex-grow: 1;
}
.el-menu-demo{
  height: 100px;
}
</style>
  