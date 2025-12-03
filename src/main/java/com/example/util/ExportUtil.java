package com.example.util;

import com.example.model.ConsultRecord;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class ExportUtil {

    public static void exportAsJSON(List<ConsultRecord> records, String path) throws IOException {
        FileWriter fw = new FileWriter(path);
        fw.write("[\n");
        for (int i = 0; i < records.size(); i++) {
            fw.write(records.get(i).toJSON());
            if (i < records.size() - 1) fw.write(",\n");
            else fw.write("\n");
        }
        fw.write("]");
        fw.close();
    }

    public static void exportAsXML(List<ConsultRecord> records, String path) throws IOException {
        FileWriter fw = new FileWriter(path);
        fw.write("<ConsultRecords>\n");
        for (ConsultRecord r : records) fw.write(r.toXML());
        fw.write("</ConsultRecords>\n");
        fw.close();
    }

    public static void exportAsTXT(List<ConsultRecord> records, String path) throws IOException {
        FileWriter fw = new FileWriter(path);
        for (ConsultRecord r : records) fw.write(r.toTXT() + "\n");
        fw.close();
    }
}
