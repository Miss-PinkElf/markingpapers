import httpInstance from "@/utils/http";


export const loginAPI = (person) => {
    return httpInstance({
        method: "POST",
        data: person,
        url:'/Person/Login'
    })

}

export const getPersonCourseListJoinedAPI=(id) => {
    return httpInstance({
        url: '/Person/courseListJoined',
        method:'GET',
        params: {
            id
        }
    })
    
}

export const getPersonCourseListTaughtAPI=(id) => {
    return httpInstance({
        url: '/Person/courseListTaught',
        method:'GET',
        params: {
            id
        }
    })
    
}

export const getHomeworkListAPI=(course_id) => {
    return httpInstance({
        url: 'Person/homeworkList',
        method: 'GET',
        params: {
            course_id
        }
    })

}
export const getCourseHomeworkMyself = (queryHomework) => {
    return httpInstance({
        url: '/Person/queryMySelfHomework',
        method: 'POST',
        data:queryHomework
    })
}

export const uploadHomeworkAPI = (article) => {
    return httpInstance({
      url: 'Person/changeHomework',
      method: 'POST',
      data:article
     })
}
//查询 老师布置的作业内容是什么
export const queryHomework = (homeworkInfo) => {
    return httpInstance({
        url: '/Person/queryHomeworkContent',
        method: 'POST',
        data:homeworkInfo
    })
}

export const queryCourseAPI = (course_id) => {
    return httpInstance({
        url: '/Person/queryCourse',
        params: {
            course_id
        }
    })
}

export const joinCourseAPI = (stuInfo) => {
    return httpInstance({
        url: '/Person/joinCourse',
        method: 'POST',
        data:stuInfo
    })
}

export const isJoinAPI = (person_id, course_id) => {
    return httpInstance({
        url: '/Person/isJoin',
        params: {
            person_id,
            course_id
        }
    })
}
export const createCourseAPI = (courseInfo) => {
    
    return httpInstance({
        url: '/Person/createCourse',
        method: 'POST',
        data:courseInfo
    })
}
export const getCourseNameAPI = (course_id) => {
    return httpInstance({
        url: '/Person/getCourseName',
        params: {
            course_id
        }
    })
}
export const queryPersonAPI = (id) => {
    return httpInstance({
        url: '/Person/queryPerson',
        params: {
            id
        }
    })
}

export const signPersonAPI = (personInfo) => {
    return httpInstance({
        url: '/Person/sign',
        method: 'POST',
        data:personInfo
    })
}

export const sendEmailCodeAPI = (email) => {
    return httpInstance({
        url: '/Person/sendEmailCode',
       
        params: {
            email
        }
    })
}

export const changeFaceImageAPI = (person) => {
    return httpInstance({
        url: '/Person/changeFaceImage',
        method: 'POST',
        data:person
    })
}

export const doSignInStuAPI = (info) => {
    return httpInstance({
        url: '/Person/doSignInStu',
        method: 'POST',
        data:info
    })
}

export const isDoSignInStu = (info) => {
    return httpInstance({
        url: '/Person/isDoSignInStu',
        method: 'POST',
        data:info
    })
}

export const updateUserInfoAPI = (info) => {
    return httpInstance({
        url: '/Person/updateUserInfo',
        method: 'POST',
        data:info
    })
}

export const updateUserPwdAPI = (inputInfo) => {
    return httpInstance({
        url: '/Person/updateUserPwd',
        method: 'POST',
        data:inputInfo
    })
}

