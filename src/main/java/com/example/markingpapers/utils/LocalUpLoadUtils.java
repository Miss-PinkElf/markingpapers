package com.example.markingpapers.utils;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Slf4j
public class LocalUpLoadUtils {

    public static String Upload(MultipartFile image) throws IOException {
        String filename=image.getOriginalFilename();

        //获取扩展名
        int index=filename.lastIndexOf(".");
        String extname=filename.substring(index);
        String newFilename= UUID.randomUUID().toString()+extname;
        String dest="D:\\BaiduNetdiskDownload\\image\\"+newFilename;
        image.transferTo(new File(dest));
        return newFilename;
    }
}
