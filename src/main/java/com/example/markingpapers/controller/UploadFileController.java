package com.example.markingpapers.controller;

import com.example.markingpapers.pojo.Result;
import com.example.markingpapers.utils.LocalUpLoadUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/upload")
public class UploadFileController {
    @PostMapping("/file")
    public Result uploadFile(MultipartFile file) throws IOException {

        System.out.println("------"+file+"------");
        String dest=LocalUpLoadUtils.Upload(file);
        System.out.println("----------upload-------- : "+dest);
        return Result.success("http://localhost:8080/staticFile/"+dest);
    }
}
