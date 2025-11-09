package com.yq.ms.utils;

import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.*;

@Log4j2
@Component
public class FileUploadUtli {

    @Value("${upload.path}")
    private String path="";
    @Value("${upload.domain}")
    private String domain="";


    /**
     * 生成图片保存路径
     *
     * @param file 图片
     * @return 路径
     */
    private String buildImgPath(MultipartFile file) {
        String originalFilename = file.getOriginalFilename();

        return new SimpleDateFormat("yyyy/MM/dd/")
                .format(new Date()) + UUID.randomUUID() + "." +
                Objects.requireNonNull(originalFilename.split("\\.")[1]);
    }

    /**
     * 上传文件
     *
     * @param file 文件
     * @return 文件访问地址
     */
    @SuppressWarnings("ResultOfMethodCallIgnored")
    public String uploadFile(MultipartFile file) {
        try {
            String fileName = this.buildImgPath(file);
            File saveFile = new File(path + "/" + fileName);
            if (!saveFile.getParentFile().exists()) {
                saveFile.getParentFile().mkdirs();
            }
            file.transferTo(saveFile);
            return domain + "/" + fileName;
        } catch (Exception e) {
            e.printStackTrace();
            log.error(e.getMessage());
        }
        return null;
    }

    /**
     * 上传文件
     *
     * @param files 文件
     * @return 文件访问地址
     */
    public List<String> uploadFileList(MultipartFile[] files) {
        if (files == null || files.length < 1) {
            return null;
        }
        List<String> list = new ArrayList<>();
        for (MultipartFile file : files) {
            list.add(this.uploadFile(file));
        }
        return list;
    }


}

