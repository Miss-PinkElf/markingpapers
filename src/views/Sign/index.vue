<script  setup>
import { ElButton, ElForm, ElMessage } from 'element-plus';
import {  ref } from 'vue'
import { useUserStore } from '@/stores/userStore'
import {sendEmailCodeAPI} from '@/apis/user'
import { useRouter } from 'vue-router';

// do not use same name with ref
const IsPassword = ref('');
const MyCode = ref(null);
const PersonInfo = ref({
  id: '',
  name: '',
  realName: '',
  school: '',
  college: '',
  real_class: '',
  password: '',
  password2:'',
  email: '',
  status: '',
})

const rules = {
  
  id: [
    { required: true, message: 'id不能为空', trigger: 'blur' },
    {

      validator: async (rule, value, callback) => {
        if (value === null || value === '')
          return;
        const { queryPerson } = useUserStore();
        console.log("value : ", value);

        const res = await queryPerson(value);
        if (res.data.code === 1)
          callback();
        else
          callback(new Error("id重复"))
      }
    }
  ],
  username: [
    { required: true, message: '用户名不能为空', trigger: 'blur' },

  ],
  password: [
    { required: true, message: '密码不能为空', trigger: 'blur' }
  ],
  isPassword: [

    {
      validator: (rule, value, callback) => {
        console.log("passwordTwo : ", value);

        if (PersonInfo.value.password === IsPassword.value)
          callback();
        else
          callback(new Error("密码不一致"));
      }

    }
  ],
  realName: [
  { required:true, message: '真实姓名不为空', trigger: 'blur' },
  ],
  email: [
    { required:true, message: '邮箱不为空', trigger: 'blur' },
    {

      validator: (rule, value, callback) => {
        console.log("email : ", value);

        const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/
        if (emailRegex.test(PersonInfo.value.email)) {
          disabled.value = false;
          callback();
        }
        else {
          disabled.value = true;
          callback(new Error("邮箱不正确"));
        }

      }
    }
  ],
  classId: [
    { required: false, message: '班级id不为空', trigger: 'blur' },
  ],
  myCode: [
    {
      validator: (rule, value, callback) => {
        if (code.value == MyCode.value)
          callback();
        else
          callback(new Error("验证码错误"));
      }
    }
  ],
  status: [
    { required: true, message: '身份必须选择', trigger: 'blur' }

  ]


}

const sendCodeButton = ref(null);
let time = ref(60);
const disabled = ref(false)
const codeMessage = ref('发送验证码');
const code = ref('');
const sendCode = async () => {
  if (PersonInfo.value.email === '')
    return;
  if (!disabled.value) {
    const res = await sendEmailCodeAPI(PersonInfo.value.email);
    console.log("code : ", res.data.data);
    code.value = res.data.data;
    disabled.value = true;
    codeMessage.value = `${time.value}秒后重新发送`;
    const countdownInterval = setInterval(() => {
      time.value--;
      codeMessage.value = `${time.value}秒后重新发送`;
      if (time.value <= 0) {
        time.value = 60;
        disabled.value = false;
        codeMessage.value = '发送验证码';
        clearInterval(countdownInterval);
      }

    }, 1000)
  }

}
const router = useRouter();
const personForm = ref(null);
const onSubmit = async () => {
  personForm.value?.validate(async (valid) => {
    console.log("sign");
    if (valid) {
      const { signPerson } = useUserStore();
      await signPerson(PersonInfo.value);
      router.replace({ path: '/login' })
      ElMessage({
        message: '注册成功',
        type:'success'
      })
    }

  })
}
</script>

<template>
  <el-form :model="PersonInfo" label-width="120px" :rules="rules" ref="personForm" style="width: 40%;">

    <el-form-item label="id" prop="id" >
      <el-input v-model="PersonInfo.id" />
    </el-form-item>

    <el-form-item label="用户名" prop="username">
      <el-input v-model="PersonInfo.username" />
    </el-form-item>

    <el-form-item label="真实姓名" prop="realName">
      <el-input v-model="PersonInfo.realName" />
    </el-form-item>

    <el-form-item label="学校" prop="school">
      <el-input v-model="PersonInfo.school" />
    </el-form-item>

    <el-form-item label="院系" prop="college">
      <el-input v-model="PersonInfo.college" />
    </el-form-item>

    <el-form-item label="班级" prop="real_class">
      <el-input v-model="PersonInfo.real_class" />
    </el-form-item>
  
    <el-form-item label="密码" prop="password">

      <el-input v-model="PersonInfo.password" />
    </el-form-item>

    <el-form-item label="再次输入密码" prop="isPassword">
      <el-input v-model="IsPassword" />
    </el-form-item>

    <el-form-item label="请输入邮箱" prop="email">
      <el-input v-model="PersonInfo.email" />
    </el-form-item>

    <el-form-item label="请输入验证码" prop="myCode">
      <el-input v-model="MyCode" />
      <el-button ref="sendCodeButton" :disabled="disabled" @click="sendCode">{{ codeMessage }}</el-button>
    </el-form-item>

    <el-form-item>
      <el-button type="primary" @click="onSubmit()">注册</el-button>
    </el-form-item>
  </el-form>
</template>

  