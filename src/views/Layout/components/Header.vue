<script setup>
import router from '@/router';
import { onMounted, ref } from 'vue';
import { queryCourseAPI } from '@/apis/user'
import { useUserStore } from '@/stores/userStore';
import {isJoinAPI,joinCourseAPI} from '@/apis/user'
import { ElMessage } from 'element-plus';
const { userInfo } = useUserStore();

const dialogFormVisible = ref(false);
const stuInfoRef = ref(null);
const formLabelWidth = '140px'
const joinClass = () => {
    dialogFormVisible.value = true
}
const stuInfo = ref({
    person_id: userInfo.data.id,
    course_id: '',
    person_name: userInfo.data.realName,
    status: 0,
    course_name: ''
});
const submit_stu = async () => {
    dialogFormVisible.value = false;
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
onMounted(() => {
   
    console.log("userInfo  :" ,userInfo);
})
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
    <div style="margin-right: 10%;">
        <label @click="router.push({ path: '/login' })"> 爱莉希雅</label>
        <el-button @click="joinClass">加入班级</el-button>
    </div>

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