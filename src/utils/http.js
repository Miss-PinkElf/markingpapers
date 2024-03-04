import axios from 'axios'
import { ElMessage } from 'element-plus'
import 'element-plus/theme-chalk/el-message.css'
import router from "@/router";
import { useUserStore } from '@/stores/userStore';
const httpInstance = axios.create(
    {
        //'http://127.0.0.1:8080'
        baseURL: 'http://127.0.0.1:8080',
        //baseURL: 'http://misspinkelf.nat300.top',
        timeout:5000
    }
    
)

httpInstance.interceptors.request.use(config => {
    const { userInfo } = useUserStore();
    const token = userInfo?.data?.token;
    console.log('in http js token : ', token);
    if (token) {
        config.headers.token = token;
        console.log("in http js config",config.headers);
    }
    return config;
}, e => Promise.reject(e))




httpInstance.interceptors.response.use(res => res, e => {
    console.log("in response",e);
    if (e.response) {

        if (e.response.status === 401)
        {
            console.log("未登录！！！！");
            const userStore = useUserStore();
            userStore.clearUserInfo();
            router.push({ path:'/login'})
        }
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