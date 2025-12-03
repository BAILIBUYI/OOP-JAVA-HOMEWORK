package com.example.service;

import com.example.model.ConsultRecord;

import java.time.format.DateTimeFormatter;
import java.util.*;

public class StatisticsService {

    // 统计每个咨询师的预约次数
    public static Map<String, Integer> countByConsultant(List<ConsultRecord> records) {
        Map<String, Integer> map = new LinkedHashMap<>();//map:key-value
        for (ConsultRecord r : records) {
            String name = r.getConsultant().getName();
            map.put(name, map.getOrDefault(name, 0) + 1);
        }
        return map;
    }

    // 统计每个房间的使用次数
    public static Map<String, Integer> countByRoom(List<ConsultRecord> records) {
        Map<String, Integer> map = new LinkedHashMap<>();
        for (ConsultRecord r : records) {
            String room = r.getRoom().getRoomId();
            map.put(room, map.getOrDefault(room, 0) + 1);
        }
        return map;
    }

    // 按天统计某段时间内每天预约数（用于折线图）
    public static Map<String, Integer> countByDay(List<ConsultRecord> records) {
        Map<String, Integer> map = new TreeMap<>();
        DateTimeFormatter df = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        for (ConsultRecord r : records) {
            String day = r.getStartTime().toLocalDate().format(df);
            map.put(day, map.getOrDefault(day, 0) + 1);
        }
        return map;
    }
}
