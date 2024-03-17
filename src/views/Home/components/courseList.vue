<script setup>
import { onMounted, ref } from 'vue';
import { useUserStore } from '@/stores/userStore';
import { useRouter } from 'vue-router';
import { ElMessage } from 'element-plus';
import { createCourseAPI } from '@/apis/user'
const router = useRouter();
// 假设 courses 是一个包含课程信息的数组
const courses = ref([]);
const selectTab = ref('joined');
const formLabelWidth = '140px'
//对话框
const dialogFormVisible = ref(false);
const courseInfo = ref({
  course_name: '',
  person_id: '',
  person_name: ''
})
const createCourse = () => {
  dialogFormVisible.value = true
}
//不能为空
const rules = {
  course_name: [
    {
      required: true, message: '课程名不能为空', trigger: 'blur'
    }
  ]
}
const courseInfoRef = ref(null);

const submit_course = async () => {
  courseInfoRef.value?.validate(async (valid) => {
    if (valid) {
      const { userInfo } = useUserStore();
      courseInfo.value.person_id = userInfo.data.id;
      courseInfo.value.person_name = userInfo.data.realName;
      await createCourseAPI(courseInfo.value);
      ElMessage({
        message: '创建成功',
        type: 'success',
      })
      dialogFormVisible.value = false;
      courseInfo.value.course_name = '';
    }
  })

}
const getCourseListMyself = () => {

  const { courseListMyself } = useUserStore();
  courses.value = courseListMyself;
  if (courses.value.length === 0)
    ElMessage("暂无加入的课");
  console.log("courses : ", courses.value);
}
const getCourseListTea = () => {
  const { courseListTaught } = useUserStore();
  courses.value = courseListTaught;
  if (courses.value.length === 0)
    ElMessage("暂无教的课");
  console.log("courses : ", courses.value);
}
const LookDetail = (id, status) => {
  console.log("course_id : ", id);
  console.log("status : ", status);

  // 计算目标 URL
  let path;
  if (status === 0)
    path = `/courseInfo/${id}`;
  else if (status === 1)
    path = `/courseInfoTeacher/${id}`;

  // 检查是否设置了路径
  if (path) {
    // 获取完整 URL
    const fullPath = router.resolve({ path }).href;

    // 在新标签页中打开 URL
    window.open(fullPath, '_blank');
  }
}
const select = async (tab) => {
  selectTab.value = tab;
  if (tab === 'joined')
    getCourseListMyself();
  else
    getCourseListTea();
}
onMounted(async () => {

  const { getUserCourseListJoined, getUserCourseListTaught } = useUserStore();

  await getUserCourseListJoined();
  await getUserCourseListTaught();

  console.log("useInfo");
  getCourseListMyself();
})


</script>

<template>
  <div class="common-layout">
    <el-container>
      <el-header>
        <el-button :class="{ active: selectTab === 'joined' }" @click="select('joined')">我加入的课</el-button>
        <el-button :class="{ active: selectTab === 'taught' }" @click="select('taught')">我教的课</el-button>
      </el-header>

      <el-main>

        <!-- 创建课程对话框 -->
        <el-dialog v-model="dialogFormVisible" title="课程信息">
          <el-form :model="courseInfo" ref="courseInfoRef" :rules="rules">
            <el-form-item label="课程名称" :label-width="formLabelWidth" prop="course_name">
              <el-input v-model="courseInfo.course_name" autocomplete="off" />
            </el-form-item>
          </el-form>
          <template #footer>
            <span class="dialog-footer">
              <el-button @click="dialogFormVisible = false">Cancel</el-button>
              <el-button type="primary" @click="submit_course">
                Confirm
              </el-button>
            </span>
          </template>
        </el-dialog>


        <el-row :gutter="20">

          <el-col :span="6" v-if="selectTab === 'taught'">
            <el-card style="margin-top: 10px;">
              <img src="/public/courseImage.png" class="image" />
              <div style="padding: 14px">
                <el-button @click="createCourse">点击创建课程</el-button>
              </div>
            </el-card>
          </el-col>

          <!-- 循环遍历课程或项目数组 -->
          <el-col :span="6" v-for="item in courses" :key="item.id">
            <el-card style="margin-top: 10px;">
<!--               <img :src="item.imageSrc" class="image" /> -->
              <img src="/public/courseImage.png" class="image" />
              <div style="padding: 14px">
                <span>{{ item.course_name }}</span>
                <div class="bottom clearfix">
                  <el-button type="text" class="button" @click="LookDetail(item.course_id, item.status)">查看详情</el-button>
                </div>
              </div>
            </el-card>
          </el-col>
        </el-row>
      </el-main>
    </el-container>
  </div>
</template>
  

  
<style scoped>
.image {
  width: 100%;
  display: block;
  border-radius: 4px;
}

.bottom .time {
  float: left;
  color: #999;
}

.bottom .button {
  float: right;
}

.active {
  background-color: blue;
  color: white;

}
</style>
  