<script  setup>
import { useUserStore } from '@/stores/userStore';
import { onMounted, ref } from 'vue'
import {sendEmailCodeAPI,updateUserPwdAPI} from '@/apis/user'
import { ElMessage } from 'element-plus';
import { useRouter } from 'vue-router';
const router = useRouter();
const info = ref({});
const { userInfo } = useUserStore();
const code = ref('');
const inputInfo = ref({
  email: '',
  id: '',
  password: '',
  password2: '',
  emailCode: ''
});
const rules = {
  email: [
    { required: true, message: '邮箱不为空', trigger: 'blur' },
    {
      validator: (rule, value, callback) => {
        if (userInfo.data.email === value) {
          disabled.value = false;
          callback();
        }
        else
          callback(new Error("邮箱错误"));
      }
    }
  ],
  password: [
  { required: true, message: '密码不为空', trigger: 'blur' },
  ],
  password2: [
    { required: true, message: '密码不为空', trigger: 'blur' },
    {
      validator: (rule, value, callback) => {
        if (value === inputInfo.value.password)
          callback();
        else
          callback(new Error("两次密码不一样"));
      }
    }
  ],
  emailCode: [
    { required: true, message: '验证码不为空', trigger: 'blur' },
    {
      validator: (rule, value, callback) => {
        console.log("value emailCode", value);
          console.log("code : ", code.value);
        if (value == code.value) {
          
          callback();
        }
        else
          callback(new Error("验证码错误"));
        }
    }
  ]


}
//发送验证码 这个有bug，未修，就是验证码错误后会清除定时器，就是变成可点击
const disabled = ref(true);
const codeMessage = ref('发送验证码');
let time = ref(60);

const sendCode = async () => {
  if (inputInfo.value.email === '')
    return;
  if (!disabled.value) {
    const res = await sendEmailCodeAPI(inputInfo.value.email);
    code.value = res.data.data;
    console.log("email code : ",res.data);
    disabled.value = true;
    codeMessage.value = `${time.value}秒重新发送`;
    const countdownInterval = setInterval(() => {
      time.value--;
      codeMessage.value = `${time.value}秒重新发送`;
      if (time.value < 0) {
        disabled.value = false;
        codeMessage.value = '发送验证码';
        clearInterval(countdownInterval);
      }
    },1000)
  }
}

onMounted(() => {
  const { userInfo } = useUserStore();
  info.value = userInfo.data;
})
const personInfoRef = ref(null);
const onSubmit = async () => {
  personInfoRef.value?.validate(async (valid) => {
    console.log("change pwd");
    if (valid)
    {
      const { userInfo } = useUserStore();
      inputInfo.value.id = userInfo.data.id;
      await updateUserPwdAPI(inputInfo.value);
      ElMessage({
        message: '修改成功',
        type:'success'
      })
      router.push({ path: '/user' });
    }
  })
}
</script>


<template>
    <el-form ref="personInfoRef" :model="inputInfo" label-width="120px" :rules="rules">

      <el-form-item label="邮箱" prop="email">
        <el-input v-model="inputInfo.email" style="width: 200px;" placeholder="请输入绑定邮箱" />
      </el-form-item>

   <el-form-item label="请输入验证码" prop="emailCode">
      <el-input v-model="inputInfo.emailCode" />
      <el-button ref="sendCodeButton" :disabled="disabled" @click="sendCode">{{ codeMessage }}</el-button>
    </el-form-item>

      <el-form-item label="新密码" prop="password">
        <el-input v-model="inputInfo.password" />
      </el-form-item> 
      
      <el-form-item label="重复密码" prop="password2">
        <el-input  v-model="inputInfo.password2" />
      </el-form-item>
     
      <el-form-item>
        <el-button type="primary" @click="onSubmit">保存</el-button>
        <el-button>Cancel</el-button>
      </el-form-item>
    </el-form>
  </template>
  
 
  <style>
  .el-input{
    width: 200px;
  }
</style>