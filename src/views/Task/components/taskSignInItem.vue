<script setup>
import { useUserStore } from '@/stores/userStore';
import { ElMessage } from 'element-plus';
import { onMounted, ref } from 'vue';
import { useRouter } from 'vue-router';
import {doSignInStuAPI,isDoSignInStu} from  '@/apis/user'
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
const dialogFormVisible = ref(false);
const formInput = ref({
    code:''
})
const doSignIn = async () => {

    console.log("signInInfo", props.signInInfo);

    const { userInfo } = useUserStore();
    console.log("userInfo  : ", userInfo.data);
    const info = {
        person_id: userInfo.data.id,
        person_name: userInfo.data.realName,
        course_id:props.signInInfo.course_id,
        taskSign_id: props.signInInfo.id,
        status: 1,
    }
    const res = await isDoSignInStu(info);
    if (res.data.code === 1) {
        ElMessage({
            message: '已经签到',
            type: 'success'
        })
        res.data = {};
        return;
    }
    if (props.signInInfo.status === 0) {
        ElMessage({
            message: '签到过期',
            type: 'warning'
        })
    
        return;
    }

   

    if (!dialogFormVisible.value)
        dialogFormVisible.value = true;
    
    

}
const submit_stu = async () => {

    const { userInfo } = useUserStore();
    console.log("userInfo  : ", userInfo.data);
    const info = {
        person_id: userInfo.data.id,
        person_name: userInfo.data.realName,
        course_id:props.signInInfo.course_id,
        taskSign_id: props.signInInfo.id,
        status: 1,
    }
 
    const res = doSignInStuAPI(info);
    ElMessage({
        message: '签到成功',
        type:'success'
    })
    
    dialogFormVisible.value = false;
    event.stopPropagation();
    formInput.value.code = '';// 阻止事件冒泡
}
const HandleCancel = () => {
    dialogFormVisible.value = false;
    event.stopPropagation(); // 阻止事件冒泡
    formInput.value.code = '';
}
onMounted(() => {
    console.log("signInInfo : ", props.signInInfo);
})
</script>


<template>
    <div class="clickable-container" @click="doSignIn">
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
            <el-dialog v-model="dialogFormVisible" title="签到">
                        <el-form :model="formInput"  >
                            <el-form-item v-if="props.signInInfo.status===2" label="签到码" :label-width="formLabelWidth">
                                <el-input v-model="formInput.code" autocomplete="off" />
                            </el-form-item>
                        </el-form>
                        <template #footer>
                            <span class="dialog-footer">
                                <el-button @click="HandleCancel">Cancel</el-button>
                                <el-button type="primary" @click="submit_stu" :disabled="props.signInInfo.code!==formInput.code">
                                    点击签到
                                </el-button>
                            </span>
                            <br>
                            <span v-if="props.signInInfo.code!==formInput.code">签到码错误</span>
                        </template>
                    </el-dialog>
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
