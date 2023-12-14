import httpInstance from "@/utils/http";


export const loginAPI = (person) => {
    return httpInstance({
        method: "POST",
        data: person,
        url:'/Person/Login'
    })

}

export const getPersonCourseListAPI=(id) => {
    return httpInstance({
        url: '/Person/courseList',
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

