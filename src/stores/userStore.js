import { ref } from "vue";
import { loginAPI ,getPersonCourseListAPI,getHomeworkListAPI} from '@/apis/user';
import { defineStore } from "pinia";

// 和用户相关
export const useUserStore = defineStore('user', () => {
    
    const userInfo = ref({
        code: '',
        data: {},
        msg:''
    })

    const courseList = ref([]);
    const getUserInfoLogin = async (person) => {
        const res = await loginAPI(person);
        userInfo.value.data = res.data.data;
        console.log("userInfo : ", userInfo.value);

        return res;
    }

    const getUserCourseList = async () => {
        const id = userInfo.value.data.id;
        console.log("userInfo : ", userInfo.value.data);
        
        console.log("id : ",id);
        const res = await getPersonCourseListAPI(id);
        courseList.value = res.data.data;
        return res;
    }
    const getPersonHomeworkList = async (course_id) => {
        const res = await getHomeworkListAPI(course_id);
        return res;
    }



    return {
        userInfo,
        getUserInfoLogin,
        getUserCourseList,
        getPersonHomeworkList
    }




}, {
    persist: true
})