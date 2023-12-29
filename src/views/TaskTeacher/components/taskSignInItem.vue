<script setup>
import { useUserStore } from '@/stores/userStore';
import { ElMessage } from 'element-plus';
import { onMounted, ref } from 'vue';
import { useRouter } from 'vue-router';
const formLabelWidth = '140px'
const props = defineProps({
    signInInfo: {
        type: Object,
        default: () => ({})//默认值用 工厂函数返回
    }
})
// 我需要知道 哪个人 哪一个课程 哪一个签到
// person_id course_id homework_id
const router = useRouter();
const SignInDetail = () => {

    router.push({ path: `/taskTeaListDetail/${props.signInInfo.course_id}/${props.signInInfo.id}/${props.signInInfo.code}` });

}

onMounted(() => {
    console.log("signInInfo : ", props.signInInfo);
})
</script>


<template>
    <div class="clickable-container" @click="SignInDetail">
        <el-container>
            <el-aside v-if="props.signInInfo.status !== 0"
                style="height: 60px; width: 60px; margin-left: 15px; margin-top: 15px;">
                <img src="/public/sign_01.png">
            </el-aside>
            <el-aside v-else style="height: 60px; width: 60px; margin-left: 15px; margin-top: 15px;">
                <img src="/public/sign_02.png">
            </el-aside>

            <el-container style=" width: 700px; margin-top: 17px; margin-bottom: 15px;">
                <el-header style="height: 40px;">{{ signInInfo.title }}</el-header>
                <el-main>
                   
                </el-main>
            </el-container>
            
        </el-container>
    </div>
</template>
<style scoped>
.clickable-container {
    cursor: pointer;
    /* 改变鼠标指针，表示可点击 */
    /* 其他想要的样式，例如悬停效果 */
}

.clickable-container:hover {
    /* 鼠标悬停时的样式，例如改变背景色、边框等 */
    background-color: #f5f5f5;
    /* 示例效果 */
}
</style>
