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
