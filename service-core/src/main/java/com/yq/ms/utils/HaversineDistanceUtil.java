package com.yq.ms.utils;

import java.math.BigDecimal;
        import java.math.RoundingMode;

/**
 * <p>
 * 根据经纬度计算总距离
 * </p>
 *
 * @author Lch
 * @dateTime 2024/2/18 13:03
 */
public class HaversineDistanceUtil {

    /**
     * 地球的平均半径
     */
    private static final double EARTH_RADIUS = 6371.0;

    /**
     * 计算距离
     * @return 米
     */
    public static BigDecimal haversineDistance(String lat1, String lon1, String lat2, String lon2) {
        BigDecimal totalDistance = BigDecimal.ZERO;
            // 将经纬度转换为弧度
            double lat1Rad = Math.toRadians(Double.valueOf(lat1));
            double lon1Rad = Math.toRadians(Double.valueOf(lon1));
            double lat2Rad = Math.toRadians(Double.valueOf(lat2));
            double lon2Rad = Math.toRadians(Double.valueOf(lon2));

            // 计算经纬度差
            double dLat = lat2Rad - lat1Rad;
            double dLon = lon2Rad - lon1Rad;

            // 使用 Haversine 公式计算距离
            double a = Math.pow(Math.sin(dLat / 2), 2) + Math.cos(lat1Rad) * Math.cos(lat2Rad) * Math.pow(Math.sin(dLon / 2), 2);
            double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
            double distanceBetweenPoints = EARTH_RADIUS * c;

            // 计算距离并累加
            totalDistance = totalDistance.add(BigDecimal.valueOf(distanceBetweenPoints));
        // 转换为米并保留两位小数
        BigDecimal bigDecimal = totalDistance.multiply(BigDecimal.valueOf(1000)).setScale(2, RoundingMode.UP);
        return bigDecimal;
    }
}