package com.yq.ms.utils;

import java.security.SecureRandom;
import java.util.Random;

public class UniqueUtil {

    private static final String SYMBOLS = "0123456789";
    private static final Random RANDOM = new SecureRandom();

    /**
     * 生成订单号 <br/>
     *
     * @return 订单号
     */
    public static synchronized Long generateNo() {
        char[] nonceChars = new char[3];
        for (int index = 0; index < nonceChars.length; ++index) {
            nonceChars[index] = SYMBOLS.charAt(RANDOM.nextInt(SYMBOLS.length()));
        }
        return Long.valueOf(new String(nonceChars) + System.currentTimeMillis());
    }

    public static void main(String[] args) {
        System.out.println(generateNo());
    }
}
