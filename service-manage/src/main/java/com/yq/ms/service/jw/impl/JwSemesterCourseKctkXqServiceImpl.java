package com.yq.ms.service.jw.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yq.ms.config.UserThreadLocal;
import com.yq.ms.entity.jw.JwCourse;
import com.yq.ms.entity.jw.JwSemesterCourseKctkXq;
import com.yq.ms.entity.jw.JwSemesterCourseUser;
import com.yq.ms.entity.order.Order;
import com.yq.ms.entity.organization.Organization;
import com.yq.ms.entity.organization.OrganizationPayConfig;
import com.yq.ms.entity.permission.User;
import com.yq.ms.mapper.jw.JwClassroomMapper;
import com.yq.ms.mapper.jw.JwCourseMapper;
import com.yq.ms.mapper.jw.JwSemesterCourseKctkXqMapper;
import com.yq.ms.mapper.jw.JwSemesterCourseUserMapper;
import com.yq.ms.mapper.order.OrderMapper;
import com.yq.ms.mapper.organization.OrganizationMapper;
import com.yq.ms.mapper.organization.OrganizationPayConfigMapper;
import com.yq.ms.mapper.permission.UserMapper;
import com.yq.ms.service.jw.JwSemesterCourseKctkXqService;
import com.yq.ms.service.order.OrderService;
import com.yq.ms.utils.wx.CommonUtil;
import com.yq.ms.utils.wx.MyWXPayConfig;
import com.yq.ms.utils.wx.WXPay;
import com.yq.ms.utils.wx.WXPayUtil;
import com.yq.ms.vo.JwSemesterCourseKctkXqVo;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * <p>
 * 教务-学期-课程-课程退课_详情 服务实现类
 * </p>
 *
 * @author zh
 * @since 2024-08-22
 */
@Service
@Transactional
public class JwSemesterCourseKctkXqServiceImpl extends ServiceImpl<JwSemesterCourseKctkXqMapper, JwSemesterCourseKctkXq> implements JwSemesterCourseKctkXqService {

    @Resource
    JwSemesterCourseKctkXqMapper jwSemesterCourseKctkXqMapper;
    @Resource
    JwSemesterCourseUserMapper jwSemesterCourseUserMapper;
    @Resource
    JwCourseMapper jwCourseMapper;
    @Resource
    OrderService orderService;
    @Resource
    OrderMapper orderMapper;
    @Resource
    OrganizationPayConfigMapper organizationPayConfigMapper;
    @Resource
    UserMapper userMapper;
    @Resource
    OrganizationMapper organizationMapper;
    @Resource
    JwClassroomMapper jwClassroomMapper;

    @Value("${notify.url}")
    private String url;
    @Override
    public IPage<JwSemesterCourseKctkXq> page(JwSemesterCourseKctkXqVo vo) {
        IPage<JwSemesterCourseKctkXq> iPage=new Page<>(vo.getPage(),vo.getSize());
        jwSemesterCourseKctkXqMapper.page(iPage,vo);
        for (int i = 0; i < iPage.getRecords().size(); i++) {
            JwSemesterCourseKctkXq jwSemesterCourseKctkXq = iPage.getRecords().get(i);
            Integer kczt=1;//待处理
            Integer czfs = jwSemesterCourseKctkXq.getCzfs();
            if (czfs==null){
                kczt=1;//待处理
            }else if (czfs==1){
                kczt=2;//已退款
            }else if (czfs==2){
                Integer fylx = jwSemesterCourseKctkXq.getFylx();
                if(fylx==0 || fylx==1 || fylx==3 || fylx==4){
                    kczt=3;//已调课
                }else{
                    kczt=4;//等待线上补交费用
                }
            }
            iPage.getRecords().get(i).setKczt(kczt);
        }
        return iPage;
    }

    @Override
    public void updateFylx(JwSemesterCourseKctkXq jwSemesterCourseKctkXq) {
        JwSemesterCourseKctkXq xq = jwSemesterCourseKctkXqMapper.selectById(jwSemesterCourseKctkXq.getId());
        if (xq==null || xq.getCzfs()!=null){
            return;
        }
        xq.setCzyhUserId(UserThreadLocal.get().getId());
        xq.setCzsj(new Date());
        if (jwSemesterCourseKctkXq.getCzfs()==1){
            xq.setCzfs(1);
            xq.setJe(jwSemesterCourseKctkXq.getJe());
            xq.setYjkcfy(new BigDecimal(0));
            xq.setBz(jwSemesterCourseKctkXq.getBz());
            xq.setFylx(jwSemesterCourseKctkXq.getFylx());
            if (jwSemesterCourseKctkXq.getJe().compareTo(new BigDecimal(0))==0){
                xq.setPayState(1);
                xq.setFylx(0);
            }
            jwSemesterCourseKctkXqMapper.updateById(xq);
            if (xq.getFylx()==4){
                //线下返回
            }else if (xq.getFylx()==3){
                //线上返回
                JwSemesterCourseUser jwSemesterCourseUser = jwSemesterCourseUserMapper.selectById(xq.getZqbmxxId());
                tk(jwSemesterCourseUser.getOrderId(),xq.getYkcfy());
            }

        }else{
            //调课
            JwCourse course = jwCourseMapper.selectById(jwSemesterCourseKctkXq.getCourseId());
            xq.setYjkcfy(course.getFy());
            xq.setPayState(0);
//            if (xq.getYjkcfy().compareTo(xq.getYkcfy())==0){
//                //加个一致
//                xq.setPayState(1);
//                xq.setFylx(0);
//            }else if (xq.getYjkcfy().compareTo(xq.getYkcfy())==-1) {
//                //小于原课程
//                xq.setJe(xq.getYkcfy().subtract(xq.getYjkcfy()));
//            }else{
//                //大于原课程
//                xq.setJe(xq.getYjkcfy().subtract(xq.getYkcfy()));
//            }
            if (jwSemesterCourseKctkXq.getJe().compareTo(new BigDecimal(0))==0){
                xq.setPayState(1);
                xq.setFylx(0);
            }
            xq.setJe(jwSemesterCourseKctkXq.getJe());

            xq.setBz(jwSemesterCourseKctkXq.getBz());

            xq.setSemesterId(jwSemesterCourseKctkXq.getSemesterId());
            xq.setOrganizationId(jwSemesterCourseKctkXq.getOrganizationId());
            xq.setCourseId(jwSemesterCourseKctkXq.getCourseId());
            xq.setFylx(jwSemesterCourseKctkXq.getFylx());
            xq.setCzfs(2);

            jwSemesterCourseKctkXqMapper.updateById(xq);
            if (xq.getFylx()==1){
                //线下补交
            }else if (xq.getFylx()==3){
                //退款退差额
                JwSemesterCourseUser jwSemesterCourseUser = jwSemesterCourseUserMapper.selectById(xq.getZqbmxxId());
                tk(jwSemesterCourseUser.getOrderId(),xq.getJe());
            }
            if (xq.getFylx()!=2){
                //写入报名信息
                xrbmxx(xq);
            }
            JwSemesterCourseUser jwSemesterCourseUser = jwSemesterCourseUserMapper.selectById(xq.getZqbmxxId());
            jwSemesterCourseUser.setTkzt(2);
            jwSemesterCourseUserMapper.updateById(jwSemesterCourseUser);
        }

    }

    @Override
    public JwSemesterCourseKctkXq get(JwSemesterCourseKctkXq jwSemesterCourseKctkXq) {
        JwSemesterCourseKctkXq xq = jwSemesterCourseKctkXqMapper.selectById(jwSemesterCourseKctkXq.getId());
        User user = userMapper.selectById(xq.getCzyhUserId());
        if (user!=null){
            xq.setCzyhUseName(user.getNickname());
        }
        Organization organization = organizationMapper.selectById(xq.getOrganizationId());
        if (organization!=null){
            xq.setOrganizationName(organization.getName());
        }


        return xq;
    }

    public void xrbmxx(JwSemesterCourseKctkXq xq){
//        JwSemesterCourseUser jwSemesterCourseUser = jwSemesterCourseUserMapper.selectById(xq.getZqbmxxId());
        JwSemesterCourseUser jwSemesterCourseUser=new JwSemesterCourseUser();
        jwSemesterCourseUser.setSemesterId(xq.getSemesterId());
        jwSemesterCourseUser.setOrganizationId(xq.getOrganizationId());
        jwSemesterCourseUser.setCourseId(xq.getCourseId());
        jwSemesterCourseUser.setUserId(xq.getUserId());
        jwSemesterCourseUser.setStudentId(xq.getStudentId());
        jwSemesterCourseUser.setState(1);
        jwSemesterCourseUserMapper.insert(jwSemesterCourseUser);

        xq.setTkzhbmxxId(jwSemesterCourseUser.getId());
        xq.setPayState(1);
        jwSemesterCourseKctkXqMapper.updateById(xq);

    }
    public void tk(Long orderId,BigDecimal je){
        Order o = orderMapper.selectById(orderId);

        String orderRefundNumber= CommonUtil.generateOrderId();//订单号
        String fee=je.multiply(new BigDecimal(100)).toBigInteger().toString();
        String yy="";
        try {
            OrganizationPayConfig organizationPayConfig = organizationPayConfigMapper.byOrganizationId(o.getOrganizationId());
            MyWXPayConfig wxPayConfig = new MyWXPayConfig();
            wxPayConfig.setAppID(organizationPayConfig.getAppId());
            wxPayConfig.setKey(organizationPayConfig.getKeyId());
            wxPayConfig.setMchID(organizationPayConfig.getMchId());
            WXPay wxPay = new WXPay(wxPayConfig);
            Map<String, String> data = new HashMap<>();
            String nonceStr = WXPayUtil.generateNonceStr();
            //随机字符串
            data.put("nonce_str", nonceStr);
            //商户订单号
            data.put("out_trade_no", o.getOrderCode());
            //商户退款单号
            data.put("out_refund_no", orderRefundNumber);
            //订单金额
            data.put("total_fee", fee);
            //退款金额
            data.put("refund_fee", fee);
            //退款结果通知url
            data.put("notify_url", url + "/api/wx/callback/refund");
            Map<String, String> result = wxPay.refund(data);
            if (result != null) {
                String returnMsg = result.get("return_msg");
                String returnCode = result.get("return_code");
                if ("OK".equals(returnMsg) && "SUCCESS".equals(returnCode)) {
                    String resultCode = result.get("result_code");
                    if ("SUCCESS".equals(resultCode)) {
                        return;
                    }
                    String errCodeDes = result.get("err_code_des");
                    log.error("退款申请失败->" + errCodeDes);

                } else {
                    TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
                    log.error("退款申请失败->" + returnMsg);
                }
            }
        }catch (Exception e){

        }
    }

}
