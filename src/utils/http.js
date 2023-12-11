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

export default httpInstance