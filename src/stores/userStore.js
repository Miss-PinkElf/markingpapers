import { ref } from "vue";
import { loginAPI ,getPersonCourseListJoinedAPI,getHomeworkListAPI,signPersonAPI,getPersonCourseListTaughtAPI,queryPersonAPI} from '@/apis/user';
import { defineStore } from "pinia";

// 和用户相关
export const useUserStore = defineStore('user', () => {
    
    const userInfo = ref({
        code: '',
        data: {},
        msg:''
    })

    const courseListMyself = ref([]);
    const courseListTaught = ref([]);
    const getUserInfoLogin = async (person) => {
        const res = await loginAPI(person);
        userInfo.value.data = res.data.data;
        console.log("userInfo : ", userInfo.value);
        return res;
    }

    const getUserCourseListJoined = async () => {
        const id = userInfo.value.data.id;
        console.log("userInfo : ", userInfo.value.data);
        console.log("id : ",id);
        const res = await getPersonCourseListJoinedAPI(id);
        courseListMyself.value = res.data.data;
        return res;
    }

    const getUserCourseListTaught = async () => {
        const id = userInfo.value.data.id;
        console.log("userInfo : ", userInfo.value.data);
        console.log("id : ",id);
        const res = await getPersonCourseListTaughtAPI(id);
        courseListTaught.value = res.data.data;
        return res;
    }

    const getPersonHomeworkList = async (course_id) => {
        const res = await getHomeworkListAPI(course_id);
        return res;
    }

    const queryPerson = async (id) => {
        const res = await queryPersonAPI(id);
        return res;
    }

    const signPerson = async (personInfo) => {
        const res = await signPersonAPI(personInfo);
        userInfo.value.data = personInfo;
        return res;
    }
    const clearUserInfo = () => {
        userInfo.data = {};
    }
    const changeFaceImage = (imageSrc) =>{
        userInfo.value.data.imgSrc = imageSrc;
    }

    return {
        userInfo,
        courseListMyself,
        courseListTaught,
        getUserInfoLogin,
        getUserCourseListJoined,
        getUserCourseListTaught,
        getPersonHomeworkList,
        queryPerson,
        signPerson,
        clearUserInfo,
        changeFaceImage

    }




}, {
    persist: true
})