package ms;

import com.alibaba.fastjson.JSON;
import com.yq.ms.ManageApplication;
import com.yq.ms.entity.jw.JwSemesterCourseTimetable;
import com.yq.ms.entity.permission.User;
import com.yq.ms.mapper.permission.UserMapper;
import com.yq.ms.service.jw.JwSemesterCourseTimetableService;
import com.yq.ms.utils.DcExcelUtil;
import com.yq.ms.utils.JwtUtil;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import javax.annotation.Resource;
import java.io.FileOutputStream;
import java.util.List;
import java.util.Map;

@SpringBootTest(classes = ManageApplication.class)
public class UserApplicationTest {
    @Resource
    UserMapper userMapper;
    @Resource
    JwSemesterCourseTimetableService jwSemesterCourseTimetableService;
    @Test
    void aa(){
        try
        {
            JwSemesterCourseTimetable jwSemesterCourseTimetable=new JwSemesterCourseTimetable();
            jwSemesterCourseTimetable.setSemesterId(1868863618836672513l);
            List<Map<String,Object>> zkb = jwSemesterCourseTimetableService.zkb(jwSemesterCourseTimetable);
            FileOutputStream fout = new FileOutputStream("./students.xls");
            new DcExcelUtil().getValue(fout,zkb);
            fout.close();
            System.out.println("导出成功");
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }

    @Test
    void aaa(){

    }

    @Test
    void b(){

    }

    public static void main(String[] args) {
    }
}
