package com.yq.ms.utils;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ZipUtil;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.yq.ms.entity.contestAndactivity.StudentRegistration;
import com.yq.ms.entity.contestAndactivity.SysDic;
import com.yq.ms.entity.contestAndactivity.model.DownloadDtoToWorks;
import lombok.extern.slf4j.Slf4j;

import javax.activation.MimetypesFileTypeMap;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.net.URL;
import java.net.URLEncoder;
import java.util.List;

/**
 * 自定义 (zip压缩包/文件) 操作工具类
 */
@Slf4j
@SuppressWarnings("all")
public class ZipFileUtils {



    /**
     * 生成Zip压缩包 )
     *
     * @param targetZipFile 生成zip存放的路径
     * @param sourceFiles   压缩包中包含的文件集合
     * @param dirWithFlag   是否将文件目录一同打包进去 (true:压缩包中包含文件目录,false:压缩包中不包含目录)
     */
    public static void generateZip(File targetZipFile, List<File> sourceFiles, boolean dirWithFlag) {
        if (CollUtil.isNotEmpty(sourceFiles)) {
            File[] fileArr = sourceFiles.toArray(new File[]{});
            ZipUtil.zip(targetZipFile, dirWithFlag, fileArr);
        }
    }

    /**
     * 下载ZIP压缩包(会对下载后的压缩包进行删除)
     *
     * @param file     zip压缩包文件
     * @param response 
     */
    public static void downloadZip(File file, HttpServletResponse response) {
        OutputStream toClient = null;
        try {
            // 以流的形式下载文件。
            BufferedInputStream fis = new BufferedInputStream(new FileInputStream(file.getPath()));
            byte[] buffer = new byte[fis.available()];
            fis.read(buffer);
            fis.close();
            // 清空response
            response.reset();
            toClient = new BufferedOutputStream(response.getOutputStream());
            response.setCharacterEncoding("UTF-8");
            response.setContentType("application/octet-stream");
            response.setHeader("Content-Disposition", file.getName());
            toClient.write(buffer);
            toClient.flush();
        } catch (Exception e) {
            log.error("下载zip压缩包过程发生异常:", e);
        } finally {
            if (toClient != null) {
                try {
                    toClient.close();
                } catch (IOException e) {
                    log.error("zip包下载关流失败:", e);
                }
            }
            //删除改临时zip包(此zip包任何时候都不需要保留,因为源文件随时可以再次进行压缩生成zip包)
            file.delete();
        }
    }

    /**
     * 任何单文件下载
     *
     * @param file     要下载的文件
     * @param response 响应
     */
    public static void downloadAnyFile(File file, HttpServletResponse response) {
        FileInputStream fileInputStream = null;
        OutputStream outputStream = null;
        try {
            fileInputStream = new FileInputStream(file);
            // 清空response
            response.reset();
            //防止文件名中文乱码
            response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(file.getName(),"UTF-8"));
            //根据文件动态setContentType
            response.setContentType(new MimetypesFileTypeMap().getContentType(file) + ";charset=UTF-8");
            outputStream = response.getOutputStream();
            byte[] bytes = new byte[2048];
            int len;
            while ((len = fileInputStream.read(bytes)) > 0) {
                outputStream.write(bytes, 0, len);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (IOException e1) {
                    e1.printStackTrace();
                }
            }
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (IOException e1) {
                    e1.printStackTrace();
                }
            }
        }
    }

    /**
     * 下载多个文件转zip压缩包
     *
     * @param mediaFileEntityList
     * @param response
     * @throws Exception
     */
    public static void dowloadToZip(List<StudentRegistration> mediaFileEntityList, HttpServletResponse response) throws Exception {

        int i = 0;
        //如果有附件 进行zip处理
        if (mediaFileEntityList != null && mediaFileEntityList.size() > 0) {
            try {
                //被压缩文件流集合
                InputStream[] srcFiles = new InputStream[mediaFileEntityList.size()];
                //被压缩文件名称
                String[] srcFileNames = new String[mediaFileEntityList.size()];

                for (StudentRegistration entity : mediaFileEntityList) {
                    /*URL url = new URL(entity.getAudioUrl());
                    URLConnection connection = url.openConnection();
                    InputStream imgIn = connection.getInputStream();*/
                        //{"time":"2024-09-10 18:15:08","url":"https://yinlang.yuanqi86586.com/files/2024/04/03/4595f51d-4515-4a37-9464-36cad1833499.mp3"}
                        String[] split = entity.getWorks().split(",");
                        String replace = split[1].replace("\"url\":\"", "").replace("\"}","");
                        String replace1 = replace.replace("https:\\", "https://");
                    entity.setWorks(replace1);

                    URL url = new URL(entity.getWorks());
                    InputStream fin = url.openStream();
                    //塞入流数组中
                    srcFiles[i] = fin;
                    int dotIndex = entity.getWorks().lastIndexOf('.');
                    String extension = entity.getWorks().substring(dotIndex + 1);
                    srcFileNames[i] = entity.getStuName()+"."+extension;

                    i++;
                }
                response.setCharacterEncoding("UTF-8");
                response.setHeader("Content-Disposition", "attachment;filename=" +
                        URLEncoder.encode("作品.zip", "UTF-8"));

                //多个文件压缩成压缩包返回
                ZipUtil.zip(response.getOutputStream(), srcFileNames, srcFiles);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

    }


    /**
     * 下载多个文件转zip压缩包
     *
     * @param mediaFileEntityList
     * @param response
     * @throws Exception
     */
    public static void dowloadToZipgai(List<StudentRegistration> mediaFileEntityList, HttpServletResponse response) throws Exception {

        int i = 0;
        //如果有附件 进行zip处理
        if (mediaFileEntityList != null && mediaFileEntityList.size() > 0) {
            try {
                Integer sum = 0;
                for (StudentRegistration entity : mediaFileEntityList) {
                    List<DownloadDtoToWorks> sysDics = JSONObject.parseArray(entity.getWorks(), DownloadDtoToWorks.class);
                    sum = sum + sysDics.size();
                }

                //被压缩文件流集合
                InputStream[] srcFiles = new InputStream[sum];
                //被压缩文件名称
                String[] srcFileNames = new String[sum];

                for (StudentRegistration entity : mediaFileEntityList) {
                    /*URL url = new URL(entity.getAudioUrl());
                    URLConnection connection = url.openConnection();
                    InputStream imgIn = connection.getInputStream();*/
                    //{"time":"2024-09-10 18:15:08","url":"https://yinlang.yuanqi86586.com/files/2024/04/03/4595f51d-4515-4a37-9464-36cad1833499.mp3"}
//                    String[] split = entity.getWorks().split(",");
//                    String replace = split[1].replace("\"url\":\"", "").replace("\"}","");
//                    String replace1 = replace.replace("https:\\", "https://");
//                    entity.setWorks(replace1);
                    List<DownloadDtoToWorks> sysDics = JSONObject.parseArray(entity.getWorks(), DownloadDtoToWorks.class);
                    for (int j = 0; j< sysDics.size();j++) {
                        URL url = new URL(sysDics.get(j).getUrl());
                        InputStream fin = url.openStream();
                        //塞入流数组中
                        srcFiles[i] = fin;
                        int dotIndex = sysDics.get(j).getUrl().lastIndexOf('.');
                        String extension = sysDics.get(j).getUrl().substring(dotIndex + 1);
                        int i1 = j + 1;
                        srcFileNames[i] = entity.getStuName()+i1+"-"+entity.getIdCard()+"."+extension;
                        i++;
                    }

                }
                response.setCharacterEncoding("UTF-8");
                response.setHeader("Content-Disposition", "attachment;filename=" +
                        URLEncoder.encode("作品.zip", "UTF-8"));

                //多个文件压缩成压缩包返回
                ZipUtil.zip(response.getOutputStream(), srcFileNames, srcFiles);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

    }


}

