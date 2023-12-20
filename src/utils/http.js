import axios from 'axios'
import { ElMessage } from 'element-plus'
import 'element-plus/theme-chalk/el-message.css'
import router from "@/router";

const httpInstance = axios.create(
    {
        baseURL: 'http://127.0.0.1:8080',
        timeout:5000
    }
    
)

httpInstance.interceptors.response.use(res => res, e => {
    if (e.response) {
        console.log("axios 拦截器 e : ", e.response);
        ElMessage({
            type: 'warning',
            message: e.response.data.msg
        })
    } else if (e.request) {
        console.log("请求已发送，但没有收到响应");
    } else {
        console.log("请求设置引起的错误");
    }

    
    return Promise.reject(e)
});

export default httpInstance