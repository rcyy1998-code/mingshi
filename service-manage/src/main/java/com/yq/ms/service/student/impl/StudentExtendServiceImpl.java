package com.yq.ms.service.student.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.entity.student.StudentExtend;
import com.yq.ms.mapper.student.StudentExtendMapper;
import com.yq.ms.service.student.StudentExtendService;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 学生-关联家长表 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-07-27
 */
@Service
public class StudentExtendServiceImpl extends ServiceImpl<StudentExtendMapper, StudentExtend> implements StudentExtendService {

}
