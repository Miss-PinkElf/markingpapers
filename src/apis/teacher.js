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
