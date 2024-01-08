<script setup>
import { onMounted, ref } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import { getHomeworkTeaContentAPI, getHomeworkStuContentAPI, markingAPI } from '@/apis/teacher'
import { ElMessage } from 'element-plus';
const router = useRouter();
const route = useRoute();
const teacherContent = ref({});
const stuContent = ref({});
const course_id = route.params.course_id;
const person_id = route.params.person_id;
const homework_id = route.params.homework_id;
const scoreInfo = ref({
    course_id: course_id,
    person_id: person_id,
    homework_id: homework_id,
    score: '',
    notes: ''

});
const initDetail = async () => {


    const homeworkInfo = {
        id: homework_id,
        class_id: course_id
    }

    const courseHomeWorkInfo = {
        course_id: course_id,
        person_id: person_id,
        homework_id: homework_id
    }

    const res_tea = await getHomeworkTeaContentAPI(homeworkInfo);
    const res_stu = await getHomeworkStuContentAPI(courseHomeWorkInfo);

    teacherContent.value = res_tea.data.data;
    stuContent.value = res_stu.data.data;
    scoreInfo.value.score = stuContent.value.score;
    scoreInfo.value.notes = stuContent.value.notes;

    console.log("tea : ", teacherContent.value);
    console.log("stu : ", stuContent.value);

}
const rules = {
    score: [
        { required: true, message: '分数不能为空', trigger: 'blur' },
        {
            validator: (rule, value, callback) => {
                if (!value) {
                    return callback();
                }
                const number = parseFloat(value);
                if (isNaN(number)) {
                    callback(new Error('分数必须是数字'));
                } else {
                    callback();
                }
            },
            trigger: 'blur'
        },
        {
            validator: (rule, value, callback) => {
                if (value < 0 || value > 100) {
                    callback(new Error('分数必须在0到100之间'));
                } else {
                    callback();
                }
            },
            trigger: 'blur'
        }
    ]
}
const scoreInfoRef = ref(null);
const submit = async () => {
    scoreInfoRef.value?.validator(async (valid) => {
        if (valid) {
            console.log("scoreInfo", scoreInfo.value);
            const res = await markingAPI(scoreInfo.value);
            ElMessage({
                message: '批改成功',
                type: 'success'
            })
            router.push({ path: `/marking/${course_id}/${homework_id}` })

        }
    })

}
onMounted(() => {
    console.log("marking-detail params  : ", route.params);
    initDetail();
})
</script>
<template>
    <div>
        题目内容
    </div>
    <div style="margin-left: 5%;" class="article-content" v-html="teacherContent.content">

    </div>
    <br>
    <div>
        学生作答情况
    </div>
    <div style="margin-left: 5%;" class="article-content" v-html="stuContent.content">

    </div>
    <br>
    <br>
    <br>
    <el-form :model="scoreInfo" :rules="rules" ref="scoreInfoRef">
        <el-form-item label="分数" prop="score">
            <el-input v-model="scoreInfo.score" style="width: 100px;" />
        </el-form-item>

        <el-form-item label="评语" prop="notes">
            <el-input v-model="scoreInfo.notes" type="textarea" style="width:200px;" />
        </el-form-item>

        <el-form-item label="">
            <el-button @click="submit"> 提交 </el-button>
        </el-form-item>


    </el-form>
</template>