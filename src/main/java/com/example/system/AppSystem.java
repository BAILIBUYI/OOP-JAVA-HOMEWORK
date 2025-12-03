package com.example.system;

import com.example.model.*;
import com.example.util.InvalidInputException;
import com.example.util.ExportUtil;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class AppSystem {
    private final List<Consultant> consultants = new ArrayList<>();
    private final List<Room> rooms = new ArrayList<>();
    private final List<Student> students = new ArrayList<>();
    private final List<ConsultRecord> records = new ArrayList<>();

    private static final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    private static final DateTimeFormatter dateFmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");


    public void loadInfo() throws IOException {
        InputStream in = getClass().getClassLoader().getResourceAsStream("info.csv");
        if (in == null) throw new FileNotFoundException("info.csv 未找到，确保 resources/info.csv 位于 classpath");
        BufferedReader br = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8));
        String line;
        while ((line = br.readLine()) != null) {
            if (line.trim().isEmpty()) continue;
            String[] arr = line.split(",", -1);
            if (arr.length == 0) continue;
            String type = arr[0].trim();
            if (type.equalsIgnoreCase("Own") && arr.length >= 6) {
                consultants.add(new OwnConsultant(arr[1].trim(), arr[2].trim(), arr[3].trim(), arr[4].trim(), arr[5].trim()));
            } else if (type.equalsIgnoreCase("Company") && arr.length >= 6) {
                consultants.add(new CompanyConsultant(arr[1].trim(), arr[2].trim(), arr[3].trim(), arr[4].trim(), arr[5].trim()));
            } else if (type.equalsIgnoreCase("Room") && arr.length >= 5) {
                rooms.add(new Room(arr[1].trim(), arr[2].trim(), arr[3].trim(), arr[4].trim()));
            }
        }
        br.close();
    }

    public List<Consultant> getConsultants() { return consultants; }
    public List<Room> getRooms() { return rooms; }
    public List<Student> getStudents() { return students; }
    public List<ConsultRecord> getRecords() { return records; }

    public void addStudent(String stuId, String name, String gender, String college, String phone, String birthday) throws InvalidInputException {
        if (name == null || name.trim().isEmpty()) throw new InvalidInputException("学生姓名不能为空");
        if (stuId == null || stuId.trim().isEmpty()) throw new InvalidInputException("学号不能为空");
        LocalDate bd;
        try {
            bd = LocalDate.parse(birthday, dateFmt);
        } catch (Exception e) {
            throw new InvalidInputException("生日格式应为 yyyy-MM-dd");
        }
        Student s = new Student(stuId.trim(), name.trim(), gender.trim(), college.trim(), phone.trim(), bd);
        students.add(s);
    }

    public String reserve(String stuName, String conName, String roomId, String startTime) throws InvalidInputException {
        Student s = findStudentByName(stuName);
        Consultant c = findConsultantByName(conName);
        Room r = findRoomById(roomId);
        LocalDateTime st;
        try {
            st = LocalDateTime.parse(startTime, fmt);
        } catch (Exception e) {
            throw new InvalidInputException("时间格式应为 yyyy-MM-dd HH:mm");
        }
        for (ConsultRecord x : records) {
            if (x.getConsultant().getName().equals(c.getName()) && x.getStartTime().equals(st)) {
                throw new InvalidInputException("该咨询师在此时间已有预约");
            }
            if (x.getRoom().getRoomId().equals(r.getRoomId()) && x.getStartTime().equals(st)) {
                throw new InvalidInputException("该房间在此时间已被占用");
            }
        }
        String id = UUID.randomUUID().toString().replaceAll("-","");
        ConsultRecord cr = new ConsultRecord(id, c, s, r, st);
        records.add(cr);
        return id;
    }

    public void finishConsult(String recordId, String endTime, String question, String result) throws InvalidInputException {
        ConsultRecord cr = findRecordById(recordId);
        if (cr == null) throw new InvalidInputException("找不到记录:" + recordId);
        LocalDateTime et;
        try {
            et = LocalDateTime.parse(endTime, fmt);
        } catch (Exception e) {
            throw new InvalidInputException("结束时间格式应为 yyyy-MM-dd HH:mm");
        }
        cr.finish(et, question, result);
    }

    public void exportRecords(String format, String path) throws IOException {
        if (format.equalsIgnoreCase("JSON")) ExportUtil.exportAsJSON(records, path);
        else if (format.equalsIgnoreCase("XML")) ExportUtil.exportAsXML(records, path);
        else if (format.equalsIgnoreCase("TXT")) ExportUtil.exportAsTXT(records, path);
        else throw new IOException("未知导出格式:" + format);
    }

    private Student findStudentByName(String name) throws InvalidInputException {
        for (Student s : students) if (s.getName().equals(name)) return s;
        throw new InvalidInputException("未找到学生:" + name);
    }
    private Consultant findConsultantByName(String name) throws InvalidInputException {
        for (Consultant c : consultants) if (c.getName().equals(name)) return c;
        throw new InvalidInputException("未找到咨询师:" + name);
    }
    private Room findRoomById(String id) throws InvalidInputException {
        for (Room r : rooms) if (r.getRoomId().equals(id)) return r;
        throw new InvalidInputException("未找到咨询室:" + id);
    }
    private ConsultRecord findRecordById(String id) {
        for (ConsultRecord r : records) if (r.getId().equals(id)) return r;
        return null;
    }
}
