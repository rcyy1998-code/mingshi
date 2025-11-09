package com.yq.ms.controller.contestAndactivity;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.common.ApiResult;
import com.yq.ms.entity.contestAndactivity.StudentRegistration;
import com.yq.ms.entity.contestAndactivity.model.EventDynamicsModel;
import com.yq.ms.entity.permission.User;
import com.yq.ms.service.contestAndactivity.StudentRegistrationService;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Objects;


/**
 * <p>
 * 学生报名表 前端控制器
 * </p>
 *
 * @author shenyuqing
 * @since 2024-07-04
 */
@RestController
@RequestMapping("/studentRegistration")
public class StudentRegistrationController {
    @Resource
    StudentRegistrationService studentRegistrationService;

    public static void main(String[] args) {
        String excelFilePath = "C:\\Users\\YQkeji-7\\Desktop\\ee.xlsx";
        importExcel(excelFilePath);
    }

    public static void importExcel(String excelFilePath) {
        try (FileInputStream file = new FileInputStream(new File(excelFilePath));
             Workbook workbook = new XSSFWorkbook(file)) {

            Sheet sheet = workbook.getSheetAt(0); // 获取第一个Sheet页
            for (Row row : sheet) { // 遍历每一行
                for (Cell cell : row) { // 遍历每一列
                    // 获取单元格数据，根据单元格类型使用不同的方法
                    switch (cell.getCellType()) {
                        case STRING:
                            System.out.print(cell.getStringCellValue() + "\t");
                            break;
                        case NUMERIC:
                            System.out.print(cell.getNumericCellValue() + "\t");
                            break;
                        case BOOLEAN:
                            System.out.print(cell.getBooleanCellValue() + "\t");
                            break;
                        case FORMULA:
                            System.out.print(cell.getCellFormula() + "\t");
                            break;
                        default: break;
                    }
                }
                System.out.println(); // 换行，表示一行数据结束
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * 上传文件批量报名参数
     * @return
     */
    @PostMapping("/add/excels")
    public ApiResult addExcels( EventDynamicsModel model) throws IOException {
        Map models =  studentRegistrationService.addExcels(model.getFile(),model);
        return ApiResult.success(models);
    }

    /**
     * 上传文件批量报名参数xin
     * @return
     */
    @GetMapping("/add/excel")
    public ApiResult addExcel(MultipartFile file) throws IOException {
        Map models =  studentRegistrationService.addExcel(file);
        return ApiResult.success(models);
    }

    /**
     * 线上线下退费
     * @param studentRegistration
     * @return
     */
    @PostMapping("/refund")
    public ApiResult refund(@RequestBody  StudentRegistration studentRegistration){
        boolean b = studentRegistrationService.refund(studentRegistration);
        return ApiResult.success(b);
    }

    /**
     * 线下收费
     * @param studentRegistration
     * @return
     */
    @PostMapping("/sf")
    public ApiResult refundOffline(@RequestBody StudentRegistration studentRegistration){
        User user = UserThreadLocal.get();
        studentRegistration.setFeeBasedAccount(user.getUsername());
        studentRegistration.setFeeExamine(1);
        studentRegistration.setFee(studentRegistration.getFeeOffline());
        studentRegistration.setPaymentDate(new Date());
        boolean b = studentRegistrationService.saveOrUpdate(studentRegistration);
        StudentRegistration byId = studentRegistrationService.getById(studentRegistration);
        if (!Objects.isNull(byId.getEntryType())&&byId.getEntryType()==2){
            byId.setIsFormal(1);
            studentRegistrationService.saveOrUpdate(byId);
        }
        return ApiResult.success(b);
    }

    /**
     * 批量报名
     * @param studentRegistration
     * @return
     * @throws JsonProcessingException
     */
    @PostMapping("save")
    public ApiResult save(@RequestBody List<StudentRegistration> studentRegistration) throws JsonProcessingException {
        Map map =  studentRegistrationService.add(studentRegistration);
        return  ApiResult.success(map);
    }


    /**
     * xy报名xin
     * @param studentRegistration
     * @return
     * @throws JsonProcessingException
     */
    @PostMapping("xyAdd")
    public ApiResult xyAdd(@RequestBody StudentRegistration studentRegistration) throws JsonProcessingException {
        Map map =  studentRegistrationService.xyAdd(studentRegistration);
        return  ApiResult.success(map);
    }

    /**
     * 批量下载
     * @param studentRegistration
     * @param response
     * @throws Exception
     */
    @PostMapping("download")
    public void download(@RequestBody List<StudentRegistration> studentRegistration,HttpServletResponse response) throws Exception {
        studentRegistrationService.download(studentRegistration,response);

    }


    /**
     * 赛事报名表再次提交
     * @param studentRegistration
     * @return
     * @throws JsonProcessingException
     */
    @PostMapping("updateOnce")
    public ApiResult updateOnce(@RequestBody StudentRegistration studentRegistration) throws JsonProcessingException {
        studentRegistrationService.updateOnce(studentRegistration);
        return  ApiResult.success();
    }



}

