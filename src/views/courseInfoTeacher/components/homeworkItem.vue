<script setup>
import { useUserStore } from '@/stores/userStore';
import { onMounted } from 'vue';
import { useRouter } from 'vue-router';
const props=defineProps({
  courseHomework: {
    type: Object,
    default:()=>({})//默认值用 工厂函数返回
  }
})
// 我需要知道 哪个人 做了哪一科的哪一个作业
// person_id course_id homework_id
const router = useRouter();
const goHomeworkDetail = () => {
  try {

  const { userInfo } = useUserStore();
  const person_id = userInfo.data.id;
  console.log("person_id", person_id);
  console.log("courseHomework",props.courseHomework?.id);

 /*  router.push({
    path:`/marking/${props.courseHomework.class_id}/${props.courseHomework.id}`,
   

  }); */
    const path = `/marking/${props.courseHomework.class_id}/${props.courseHomework.id}`;
    const fullPath = router.resolve({ path }).href;
    window.open(fullPath, '_blank');
  // 状态参数不能用 ？？？？？
  } catch (error) {
    console.error('Error in goHomeworkDetail:', error);
  }
}
onMounted(() => {
  
})
</script>


    <template> 

  <div class="clickable-container"  @click="goHomeworkDetail">
    <el-container>
      <el-aside style="height: 60px; width: 60px; margin-left: 15px; margin-top: 15px;">
        <img src="/public/homeworkImage.png">
      </el-aside>
      <el-container style=" width: 700px; margin-top: 17px; margin-bottom: 15px;">
        <el-header style="height: 40px;">{{courseHomework.title}}</el-header>
        <el-main></el-main>
      </el-container>
    </el-container>
  </div>

</template>
<style scoped>
.clickable-container {
  cursor: pointer; /* 改变鼠标指针，表示可点击 */
  /* 其他想要的样式，例如悬停效果 */
}

.clickable-container:hover {
  /* 鼠标悬停时的样式，例如改变背景色、边框等 */
  background-color: #f5f5f5; /* 示例效果 */
}
</style>
