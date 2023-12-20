<script setup>
import { onMounted, ref } from 'vue';
import { useRoute } from 'vue-router';
import { getCourseHomeworkMyself } from '@/apis/user'
import '@wangeditor/editor/dist/css/style.css'
import { onBeforeUnmount,  shallowRef, } from 'vue'
import { Editor, Toolbar } from '@wangeditor/editor-for-vue'
import { Boot } from '@wangeditor/editor'
import attachmentModule from '@wangeditor/plugin-upload-attachment'
import { uploadHomeworkAPI ,queryHomework} from '@/apis/user'
import { useUserStore } from '@/stores/userStore';
import router from '@/router';
import { ElMessage } from 'element-plus';
// props 用来 传入一些必要的信息
// 我需要知道 谁 写了哪一科 的什么作业 同时我需要知道 作业内容 和我写的是什么 我的得分是什么
const teacherHomework = ref({});//布置的作业是什么
const homeworkDetailMyself = ref({});//我作业中写了什么
const { userInfo } = useUserStore();

const route = useRoute();
const routeParams = route.params;
const homeworkDetail = ref({});
const getDetail = async () => {
    console.log("params",routeParams);
    const queryHomework = {
        person_id:routeParams.person_id,
        homework_id: routeParams.homework_id,
        course_id:routeParams.course_id
    }
    console.log(queryHomework);
    const res = await getCourseHomeworkMyself(queryHomework);
     res.data.data.person_id = queryHomework.person_id;
    res.data.data.homework_id = queryHomework.homework_id;
    res.data.data.course_id = queryHomework.course_id;
    homeworkDetail.value = res.data.data; 
    console.log("res : ", res.data);
    console.log("homeworkDetail : ",homeworkDetail.value);
}

const initDetail =async () => {
  // 用来初始化 两个内容
  console.log("props homeworkDetail : ",homeworkDetail.value);
  homeworkDetailMyself.value = homeworkDetail.value;
  const homeworkInfo = {
    id: homeworkDetail.value.homework_id,
    class_id: homeworkDetail.value.course_id
  };

 const res = await queryHomework(homeworkInfo);
  console.log("res queryHomework: ", res.data);
  teacherHomework.value = res.data.data;
  
}


onMounted(async () => {

    await getDetail();
   await  initDetail();
   
    setTimeout(() => {
    valueHtml.value = homeworkDetail.value.content;
  }, 1500)
})


//富文本编辑器


// 注册。要在创建编辑器之前注册，且只能注册一次，一定要判断，不可重复注册。
if (Boot.plugins.length < 13) {
  //判断如果已经插入进去，不在二次插入
  Boot.registerModule(attachmentModule);
}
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
    }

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

const submit = async () => {
  //console.log(toolbar.getConfig().toolbarKeys);
  const article = {
    course_id: homeworkDetail.value.course_id,
    homework_id: homeworkDetail.value.homework_id,
    person_id: homeworkDetail.value.person_id,
    person_name: userInfo.data.realName,
    content: valueHtml.value,
    score: '',
   
  }
  const res = await uploadHomeworkAPI(article);
  router.push({ path: `/courseInfo/${routeParams.course_id}` })
  ElMessage({
    message: '提交成功',
    type:'success'
  })
  
}


</script>

<template>
     <el-button @click="submit">提交</el-button>

<div style="margin-left:20px;" class="article-content" v-html="teacherHomework.content">
  </div>

  <div>
    <span>得分 : <span v-if=" homeworkDetailMyself.score===null">暂无评分</span> {{ homeworkDetailMyself.score }}</span>
    <br>
    <p>
      评语
      {{ homeworkDetailMyself.notes }}
    </p>
  </div>


<div style="border: 1px solid #ccc">
  <Toolbar style="border-bottom: 1px solid #ccc" :editor="editorRef" :defaultConfig="toolbarConfig"  />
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