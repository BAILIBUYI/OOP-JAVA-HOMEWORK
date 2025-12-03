package com.example.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ConsultRecord {
    private String id;
    private Consultant consultant;
    private Student student;
    private Room room;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String question;
    private String result;

    private static final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public ConsultRecord(String id, Consultant consultant, Student student, Room room, LocalDateTime startTime) {
        this.id = id;
        this.consultant = consultant;
        this.student = student;
        this.room = room;
        this.startTime = startTime;
    }

    public String getId() { 
        return id; 
    }
    public Consultant getConsultant() { 
        return consultant; 
    }
    public Student getStudent() { 
        return student; 
    }
    public Room getRoom() { 
        return room; 
    }
    public LocalDateTime getStartTime() { 
        return startTime; 
    }
    public LocalDateTime getEndTime() { 
        return endTime; 
    }
    public String getQuestion() { 
        return question; 
    }
    public String getResult() { 
        return result; 
    }

    public void finish(LocalDateTime endTime, String question, String result) {
        this.endTime = endTime;
        this.question = question;
        this.result = result;
    }

    public String toJSON() {
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        sb.append(String.format("\"id\":\"%s\",", id));
        sb.append("\"consultant\":").append(consultant.toString()).append(",");
        sb.append("\"student\":").append(student.toString()).append(",");
        sb.append("\"room\":").append(room.toString()).append(",");
        sb.append(String.format("\"startTime\":\"%s\",", startTime.format(fmt)));
        sb.append(String.format("\"endTime\":\"%s\",", endTime==null? "": endTime.format(fmt)));
        sb.append(String.format("\"question\":\"%s\",", question==null? "": escape(question)));
        sb.append(String.format("\"result\":\"%s\"", result==null? "": escape(result)));
        sb.append("}");
        return sb.toString();
    }

    public String toXML() {
        StringBuilder sb = new StringBuilder();
        sb.append("<ConsultRecord>\n");
        sb.append(String.format("  <id>%s</id>\n", id));
        sb.append(String.format("  <consultant>%s</consultant>\n", consultant.getName()));
        sb.append(String.format("  <student>%s</student>\n", student.getName()));
        sb.append(String.format("  <room>%s</room>\n", room.getRoomId()));
        sb.append(String.format("  <startTime>%s</startTime>\n", startTime.format(fmt)));
        sb.append(String.format("  <endTime>%s</endTime>\n", endTime==null? "": endTime.format(fmt)));
        sb.append(String.format("  <question>%s</question>\n", question==null? "": escapeXml(question)));
        sb.append(String.format("  <result>%s</result>\n", result==null? "": escapeXml(result)));
        sb.append("</ConsultRecord>\n");
        return sb.toString();
    }

    public String toTXT() {
        String sep = "_";
        return id + sep + consultant.getName() + sep + student.getName() + sep +
                room.getRoomId() + sep + startTime.format(fmt) + sep +
                (endTime==null? "": endTime.format(fmt)) + sep +
                (question==null? "": question.replaceAll("\\s+"," ")) + sep +
                (result==null? "": result.replaceAll("\\s+"," "));
    }

    private String escape(String s) {
        if (s == null) return "";
        return s.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n","\\n");
    }
    private String escapeXml(String s) {
        if (s==null) return "";
        return s.replace("&","&amp;").replace("<","&lt;").replace(">","&gt;").replace("\"","&quot;").replace("'","&apos;");
    }
}
