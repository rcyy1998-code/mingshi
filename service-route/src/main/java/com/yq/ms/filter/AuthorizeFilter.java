package com.yq.ms.filter;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.yq.ms.entity.common.ErrorCode;
import com.yq.ms.utils.JwtUtil;
import com.yq.ms.utils.RedisUtil;
import io.jsonwebtoken.Claims;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpHeaders;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import javax.annotation.Resource;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 鉴权过滤器 验证token
 */
@Component
public class AuthorizeFilter implements GlobalFilter, Ordered {
    private static final String AUTHORIZE_TOKEN = "token";
    private boolean sso=false;
//    @Value("${zh.permit_through}")
//    private List<String> list;
    @Resource
    RedisUtil redisUtil;

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        //1. 获取请求
        ServerHttpRequest request = exchange.getRequest();
        //2. 则获取响应
        ServerHttpResponse response = exchange.getResponse();
        //3. 如果是登录请求则放行
        List<String> list=new ArrayList<>();
        list.add("/manage/login");
        list.add("/user/login");
        list.add("/manage/wx/callback");
        list.add("/manage/wx/callback/refund");
        list.add("/user/wx/callback");
        list.add("/user/wx/callback/refund");
        list.add("/user/banner/page");
        list.add("/user/commodity-message/list");
        list.add("/user/commodity-message/all/byId");
        list.add("/user/commodity-type/list");
        list.add("/user/publicity-type/page");
        list.add("/user/publicity-message/byType");
        list.add("/user/publicity-message/byId");
        list.add("/user/slideshow/all");
        list.add("/user/dance-healthy/list");
        list.add("/user/dance-healthy/detail");
        list.add("/department-position/all");
        list.add("/user/department-position/all");
        list.add("/user/agreement/get");
        list.add("/user/agreement/list");
        list.add("/user/wx/callback-contest");
        list.add("/user/wx/callback/refundContest");
        list.add("/user/wx/callback-activity");
        list.add("/js/wx/callback");
        list.add("/js/wx/callback/refund");
        if (list.contains(request.getURI().getPath())) {
           return chain.filter(exchange);
        }
        //4. 获取请求头
        HttpHeaders headers = request.getHeaders();
        //5. 请求头中获取令牌
        String token = headers.getFirst(AUTHORIZE_TOKEN);

        //6. 判断请求头中是否有令牌
        if (StringUtils.isEmpty(token)) {
            // 返回json
            response.getHeaders().set("content-type","application/json;charset=utf-8");
            // 初始容量：元素个数/0.75+1
            Map<String,Object> map = new HashMap<>();
            map.put("code", ErrorCode.QJ_1001.getCode());
            map.put("msg", ErrorCode.QJ_1001.getMsg());

            ObjectMapper objectMapper = new ObjectMapper();
            byte[] bytes = new byte[0];
            try {
                bytes = objectMapper.writeValueAsBytes(map);
            } catch (JsonProcessingException e) {
                e.printStackTrace();
            }
            DataBuffer dataBuffer = response.bufferFactory().wrap(bytes);
            return response.writeWith(Mono.just(dataBuffer));
        }


        //9. 如果请求头中有令牌则解析令牌
        try {
            Claims claims = JwtUtil.parseJWT(token);
            //以下两行代码表示把token放入请求头中
            String subject = claims.getSubject();
            //单点登录
            if (sso){
                JSONObject jsonObject = JSON.parseObject(subject);
                Long id = jsonObject.getLong("id");
                boolean b = redisUtil.hasKey(id + "-manage");
                if (!b){
                    // 返回json
                    response.getHeaders().set("content-type","application/json;charset=utf-8");
                    // 初始容量：元素个数/0.75+1
                    Map<String,Object> map = new HashMap<>();
                    map.put("code", ErrorCode.QJ_1002.getCode());
                    map.put("msg", ErrorCode.QJ_1002.getMsg());

                    ObjectMapper objectMapper = new ObjectMapper();
                    byte[] bytes = new byte[0];
                    try {
                        bytes = objectMapper.writeValueAsBytes(map);
                    } catch (JsonProcessingException je) {
                        je.printStackTrace();
                    }
                    DataBuffer dataBuffer = response.bufferFactory().wrap(bytes);
                    return response.writeWith(Mono.just(dataBuffer));
                }
            }



            ServerHttpRequest shr = request.mutate().header("tokenInfo", URLEncoder.encode(subject,"UTF-8")).build();
            exchange.mutate().request(shr).build();
        } catch (Exception e) {
            e.printStackTrace();
            // 返回json
            response.getHeaders().set("content-type","application/json;charset=utf-8");
            // 初始容量：元素个数/0.75+1
            Map<String,Object> map = new HashMap<>();
            map.put("code", ErrorCode.QJ_1002.getCode());
            map.put("msg", ErrorCode.QJ_1002.getMsg());

            ObjectMapper objectMapper = new ObjectMapper();
            byte[] bytes = new byte[0];
            try {
                bytes = objectMapper.writeValueAsBytes(map);
            } catch (JsonProcessingException je) {
                je.printStackTrace();
            }
            DataBuffer dataBuffer = response.bufferFactory().wrap(bytes);
            return response.writeWith(Mono.just(dataBuffer));
        }
        //12. 放行
        return chain.filter(exchange);
    }

    @Override
    public int getOrder() {
        return 0;
    }
}

