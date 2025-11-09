package com.yq.ms.controller.file;


import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.utils.FileUploadUtli;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;

/**
 * 文件上传
 */
@RestController
@RequestMapping
public class FileUploadController {

    @Resource
    private FileUploadUtli fileUploadUtli;

    /**
     * 单文件上传
     *
     * @param file 文件
     */
    @ResponseBody
    @PostMapping("upload/file")
    public ApiResult uploadFile(@RequestParam("file") MultipartFile file) {
        return ApiResult.ok().data(fileUploadUtli.uploadFile(file));
    }

    /**
     * 多文件上传
     *
     */
    @ResponseBody
    @PostMapping("upload/files")
    public ApiResult uploadFiles(@RequestParam("files") MultipartFile[] files) {
        return ApiResult.ok().data(fileUploadUtli.uploadFileList(files));
    }

}
