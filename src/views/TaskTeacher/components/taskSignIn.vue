<script setup>
import { ElMessage } from 'element-plus';
import { ref } from 'vue'
import { useRoute, useRouter } from 'vue-router';
import moment from 'moment';
import { addSignInAPI } from '@/apis/teacher'

const route = useRoute();
const router = useRouter();
const taskSignInInfo = ref({
    title: '',
    begin_time: '',
    end_time: '',
    course_id: route.params.id,
    code: '',
    status: 1
});
const range_time = ref([]);
const isCode = ref(true);

const handleChange = () => {
    console.log(isCode.value);
    if (isCode.value)
        taskSignInInfo.value.status = 2;
    else
        taskSignInInfo.value.code = '';
}

const submit = async () => {
    taskSignInInfo.value.begin_time = moment(range_time.value[0]).format('YYYY-MM-DDTHH:mm:ss');
    taskSignInInfo.value.end_time = moment(range_time.value[1]).format('YYYY-MM-DDTHH:mm:ss');

    console.log("taskSignIn", taskSignInInfo.value);
    if (isCode)
        taskSignInInfo.value.status = 2;
    const res = await addSignInAPI(taskSignInInfo.value);
    console.log("res : ", res.data);
    ElMessage({
        message: '添加成功',
        type: 'success'
    });

    router.replace({ path: `/taskTeaList/${route.params.id}` });

    /* setTimeout(() => {
       window.close();
    }, 500); */
}
</script>

<template>
    <el-form :model="taskSignInInfo" label-width="150px" style=" margin-top: 20px;">
        <el-form-item label="Title">
            <el-input v-model="taskSignInInfo.title" style="width: 200px;" />
        </el-form-item>
        <el-form-item label="时间" style="width: 600px;">
            <el-date-picker v-model="range_time" type="datetimerange" start-placeholder="开始日期" end-placeholder="结束日期"
                format="YYYY-MM-DDTHH:mm:ss" style="width: 200px;" />
        </el-form-item>

        <el-form-item label="是否添加签到码">
            <el-switch v-model="isCode" @change="handleChange" />
        </el-form-item>

        <el-form-item v-if="isCode" label="签到码">
            <el-input v-model="taskSignInInfo.code" style="width: 200px;" />
        </el-form-item>
        <el-form-item>
            <el-button @click="submit">提交</el-button>
        </el-form-item>
    </el-form>
    <br>
</template>
  

  