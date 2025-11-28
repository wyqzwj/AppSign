package com.appsign.attendance.common;

import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

public class FileUploadUtil {

    // 默认上传路径
    private static final String DEFAULT_UPLOAD_PATH = "uploads/";

    /**
     * 上传文件
     * @param file 上传的文件
     * @return 文件保存后的路径
     * @throws IOException 上传异常
     */
    public static String uploadFile(MultipartFile file) throws IOException {
        if (file.isEmpty()) {
            throw new IOException("上传文件不能为空");
        }

        // 获取文件原始名称
        String originalFilename = file.getOriginalFilename();
        // 获取文件扩展名
        String extension = originalFilename.substring(originalFilename.lastIndexOf(".") + 1);
        // 生成唯一文件名
        String fileName = UUID.randomUUID().toString() + "." + extension;

        // 创建上传目录
        File uploadDir = new File(DEFAULT_UPLOAD_PATH);
        if (!uploadDir.exists()) {
            uploadDir.mkdirs();
        }

        // 创建文件对象
        File dest = new File(DEFAULT_UPLOAD_PATH + fileName);
        // 保存文件
        file.transferTo(dest);

        // 返回文件路径
        return DEFAULT_UPLOAD_PATH + fileName;
    }

    /**
     * 删除文件
     * @param filePath 文件路径
     * @return 是否删除成功
     */
    public static boolean deleteFile(String filePath) {
        File file = new File(filePath);
        if (file.exists()) {
            return file.delete();
        }
        return false;
    }
}