import httpInstance from "@/utils/http";



export const addHomework = (homeworkInfo) => {
  const formData = new FormData();
  Object.keys(homeworkInfo).forEach(key => {
    if (key !== 'file') {
      formData.append(key, homeworkInfo[key]);
    } else if (homeworkInfo.file) {
      formData.append('file', homeworkInfo.file);
    }
  });

  return httpInstance({
    url: '/teacher/addHomework',
    method: 'POST',
    data: formData,
    headers: {
      'Content-Type': 'multipart/form-data'
    }
  });
};

export const CreateHomeWorkAPI = (homeworkInfo) => {
  return httpInstance({
    url: 'Teacher/addHomework',
    method: 'POST',
    data:homeworkInfo
  })
}

export const getPersonHomeworkListAPI = (course_id, homework_id) => {
  return httpInstance({
    url: '/Teacher/getHomeworkList',
    params: {
      course_id,
      homework_id
    }
  })
}
export const getHomeworkTeaContentAPI = (homeworkInfo) => {
  return httpInstance({
    url: '/Teacher/getHomeworkTeaContent',
    method: 'POST',
    data:homeworkInfo
  })
}

export const getHomeworkStuContentAPI = (courseHomeWorkInfo) => {
  return httpInstance({
    url: '/Teacher/getHomeworkStuContent',
    method: 'POST',
    data:courseHomeWorkInfo
  })
}
export const markingAPI = (scoreInfo) => {
  return httpInstance({
    url: '/Teacher/marking',
    method: 'POST',
    data:scoreInfo
  })
}

export const ImportStuAPI = (stuInfo) => {
  return httpInstance({
    url: '/Teacher/ImportStu',
    method: 'POST',
    data:stuInfo
  })
}

export const getStuListAPI=(course_id) => {
  return httpInstance({
    url: '/Teacher/getStuList',
    params: {
      course_id
    }
  })
}

export const deleteStuAPI = (stuInfo) => {
  return httpInstance({
    url: '/Teacher/deleteStu',
    method: 'POST',
    data:stuInfo
  })
}

export const deleteStuListAPI = (stuInfoList) => {
  return httpInstance({
    url: '/Teacher/deleteStuList',
    method: 'POST',
    data:stuInfoList
  })
}

export const countNotSubmitAPI = (course_id, homework_id) => {
  return httpInstance({
    url: '/Teacher/countNotSubmit',
    params: {
      course_id,
      homework_id
    }
  })
}
export const addSignInAPI = (taskSignInInfo) => {
  return httpInstance({
    url: '/Teacher/addSignIn',
    method: 'POST',
    data:taskSignInInfo
  })
}


export const getSignInListAPI=(course_id) => {
  return httpInstance({
    url: '/Teacher/getSignInList',
    params: {
      course_id
    }
  })
}


export const getStuHasSignInListAPI = (taskSignInInfo) => {
  return httpInstance({
    url: '/Teacher/getStuHasSignInList',
    method: 'POST',
    data:taskSignInInfo
  })
}

export const getStuNoSignInListAPI = (taskSignInInfo) => {
  return httpInstance({
    url: '/Teacher/getStuNoSignInList',
    method: 'POST',
    data:taskSignInInfo
  })
}

