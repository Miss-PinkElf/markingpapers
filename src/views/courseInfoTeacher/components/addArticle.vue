
<script setup>
import '@wangeditor/editor/dist/css/style.css'
import { onBeforeUnmount, ref, shallowRef, onMounted } from 'vue'
import { Editor, Toolbar } from '@wangeditor/editor-for-vue'
import { Boot } from '@wangeditor/editor'
import attachmentModule from '@wangeditor/plugin-upload-attachment'
import { CreateHomeWorkAPI } from '@/apis/teacher'
import moment from 'moment';
import { useUserStore } from '@/stores/userStore';
import { useRoute } from 'vue-router'
import { ElMessage } from 'element-plus';
const { userInfo } = useUserStore();
const route = useRoute();

// 注册。要在创建编辑器之前注册，且只能注册一次，一定要判断，不可重复注册。
if (Boot.plugins.length < 13) {
  //判断如果已经插入进去，不在二次插入
  Boot.registerModule(attachmentModule);
}


const homeworkInfo = ref({

  title: '',
  content: '',
  begin_time: '',
  end_time: '',
  class_id: route.params.id,
  status: 1
});
const range_time = ref([]);
onMounted(() => {
  initDetail();
  setTimeout(() => {
    valueHtml.value = '测试'
  }, 1500)
})

const initDetail = () => {


}
const formatDateTime = (date) => {
  return moment(date).format('YYYY-MM-DDTHH:mm:ss');
};
const rules = {
  title: [
    { required: true, message: '标题不为空', trigger: 'blur' }
  ]
}
const homeworkRef = ref(null);
const submit = async () => {
  
  homeworkRef.value?.validate(async (valid) => {
    if (valid) {

      homeworkInfo.value.begin_time = (range_time.value[0]);
      homeworkInfo.value.end_time = (range_time.value[1]);

      /*    homeworkInfo.value.begin_time = formatDateTime(range_time[0]);
        homeworkInfo.value.end_time = formatDateTime(range_time[1]); */

      homeworkInfo.value.content = valueHtml.value;
      console.log("addHomework homeworkInfo : ", homeworkInfo.value);
      console.log("course_id : ", route.params.id);
      const res = await CreateHomeWorkAPI(homeworkInfo.value);

      ElMessage({
        message: '添加成功',
        type: 'success'
      })

      setTimeout(() => {
        window.close();
      }, 500);


    }
  })


}


//下面是对于富文本编辑器的配置

// 注册附件上传模块

const editorRef = shallowRef()
const valueHtml = ref('')

// 配置工具栏和编辑器
const toolbarConfig = {
  // 插入上传附件菜单
  insertKeys: {
    index: 0,
    keys: ['uploadAttachment'],
  },
  // 其他配置...
}
const editorConfig = {
  placeholder: '请输入内容...',
  MENU_CONF: {
    uploadAttachment: {
      hoverbarKeys: {
        attachment: {
          menuKeys: ['downloadAttachment'], // “下载附件”菜单
        },
      },
      // 上传附件的配置
      server: 'http://localhost:8080/upload/file',
      headers: {
        token: userInfo.data.token,
      },
      maxFileSize: 100 * 1024 * 1024,
      fieldName: 'file',
      customInsert(res, file, insertFn) {
        console.log('customInsert', res);
        const url = res.data;

        if (!url) {
          throw new Error('url is empty');
        }

        // 插入附件到编辑器
        insertFn(`附件--${file.name}`, url);
      },
      // 其他配置...
    },
    uploadImage: {
      //上传图片的配置
      fieldName: 'file',
      server: 'http://localhost:8080/upload/file',
      maxFileSize: 100 * 1024 * 1024,
      headers: {
        token: userInfo.data.token,
      },
      customInsert(res, insertFn) {                  // JS 语法
        // res 即服务端的返回结果

        // 从 res 中找到 url alt href ，然后插入图片
        console.log(res);
        const url = res.data;
        const alt = "";
        const href = "";
        insertFn(url, alt, href)
      },
    },
    uploadVideo: {
      //上传视频
      fieldName: 'file',
      server: 'http://localhost:8080/upload/file',
      maxFileSize: 100 * 1024 * 1024,
      headers: {
        token: userInfo.data.token,
      },
      customInsert(res, insertFn) {                  // JS 语法
        // res 即服务端的返回结果

        // 从 res 中找到 url alt href ，然后插入图片
        console.log(res);
        const url = res.data;
        insertFn(url)
      },

    },

    // 其他菜单配置...
  },
  // 其他配置...
}
// 组件销毁时，也及时销毁编辑器
onBeforeUnmount(() => {
  if (editorRef.value) {
    editorRef.value.destroy()
  }
})

const handleCreated = (editor) => {
  editorRef.value = editor // 记录 editor 实例，重要！
}


</script>



<template>
  <el-button @click="submit">提交</el-button>

  <el-form :model="homeworkInfo" :rules="rules" ref="homeworkRef" label-width="70px"
    style="margin-left: 50px; margin-top: 20px;">
    <el-form-item label="Title" prop="title">
      <el-input v-model="homeworkInfo.title" style="width: 200px;" />
    </el-form-item>
    <el-form-item label="时间" style="width: 600px;">
      <el-date-picker v-model="range_time" type="datetimerange" start-placeholder="开始日期" end-placeholder="结束日期"
        format="YYYY-MM-DDTHH:mm:ss" style="width: 200px;" />
    </el-form-item>
  </el-form>


  <div style="border: 1px solid #ccc">
    <Toolbar style="border-bottom: 1px solid #ccc" :editor="editorRef" :defaultConfig="toolbarConfig" />
    <Editor style="height: 500px; overflow-y: hidden;" v-model="valueHtml" :defaultConfig="editorConfig"
      @onCreated="handleCreated" />
  </div>
</template>


<style>
.attachment-link {
  background-color: blue;
  color: white;
  padding: 5px 10px;
  border-radius: 4px;
  text-decoration: none;
  display: inline-block;
  margin-top: 10px;
}
</style>