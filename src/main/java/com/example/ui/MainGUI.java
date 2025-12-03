package com.example.ui;

import com.example.model.*;
import com.example.system.AppSystem;
import com.example.util.InvalidInputException;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class MainGUI extends JFrame {
    private AppSystem app = new AppSystem();
    private JTextArea textArea;
    private static final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public MainGUI() {
        setTitle("就业咨询预约系统");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000,700);
        setLocationRelativeTo(null);

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.setBorder(new EmptyBorder(8,8,8,8));

        RoundButton btnLoad = new RoundButton("载入 info.csv");
        RoundButton btnShowCons = new RoundButton("显示咨询师(JSON)");
        RoundButton btnShowRooms = new RoundButton("显示咨询室(JSON)");
        RoundButton btnAddStu = new RoundButton("增加学生");
        RoundButton btnReserve = new RoundButton("预约咨询");
        RoundButton btnFinish = new RoundButton("完成咨询");
        RoundButton btnExport = new RoundButton("导出记录");
        RoundButton btnChart = new RoundButton("统计图表");

        top.add(btnLoad); top.add(btnShowCons); top.add(btnShowRooms);
        top.add(btnAddStu); top.add(btnReserve); top.add(btnFinish);
        top.add(btnExport); top.add(btnChart);

        textArea = new JTextArea();
        textArea.setEditable(false);
        JScrollPane scroll = new JScrollPane(textArea);

        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.add(scroll, BorderLayout.CENTER);

        JPanel right = new JPanel(new BorderLayout());
        right.setPreferredSize(new Dimension(320, 0));
        right.setBorder(new EmptyBorder(8,8,8,8));
        JLabel infoLabel = new JLabel("系统信息");
        JTextArea infoArea = new JTextArea();
        infoArea.setEditable(false);
        right.add(infoLabel, BorderLayout.NORTH);
        right.add(new JScrollPane(infoArea), BorderLayout.CENTER);

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, leftPanel, right);
        split.setDividerLocation(640);

        getContentPane().add(top, BorderLayout.NORTH);
        getContentPane().add(split, BorderLayout.CENTER);

        btnLoad.addActionListener(e -> {
            try {
                app.loadInfo(); // classpath load
                append("已加载 info.csv (咨询师:" + app.getConsultants().size() + ", 咨询室:" + app.getRooms().size() + ")");
                infoArea.setText("咨询师数: " + app.getConsultants().size() + "\\n咨询室数: " + app.getRooms().size());
            } catch (Exception ex) {
                showError(ex.getMessage());
            }
        });

        btnShowCons.addActionListener(e -> {
            List<Consultant> list = app.getConsultants();
            StringBuilder sb = new StringBuilder();
            sb.append("[\\n");
            for (int i = 0; i < list.size(); i++) {
                sb.append(list.get(i).toString());
                if (i < list.size()-1) sb.append(",\\n");
            }
            sb.append("\\n]");
            append(sb.toString());
        });

        btnShowRooms.addActionListener(e -> {
            List<Room> list = app.getRooms();
            StringBuilder sb = new StringBuilder();
            sb.append("[\\n");
            for (int i = 0; i < list.size(); i++) {
                sb.append(list.get(i).toString());
                if (i < list.size()-1) sb.append(",\\n");
            }
            sb.append("\\n]");
            append(sb.toString());
        });

        btnAddStu.addActionListener(e -> {
            JTextField idField = new JTextField();
            JTextField nameField = new JTextField();
            JTextField genderField = new JTextField();
            JTextField collegeField = new JTextField();
            JTextField phoneField = new JTextField();
            JTextField bdField = new JTextField();
            Object[] msg = {
                    "学号:", idField,
                    "姓名:", nameField,
                    "性别:", genderField,
                    "学院:", collegeField,
                    "联系电话:", phoneField,
                    "生日(yyyy-MM-dd):", bdField
            };
            int option = JOptionPane.showConfirmDialog(this, msg, "增加学生", JOptionPane.OK_CANCEL_OPTION);
            if (option == JOptionPane.OK_OPTION) {
                try {
                    app.addStudent(idField.getText(), nameField.getText(), genderField.getText(),
                            collegeField.getText(), phoneField.getText(), bdField.getText());
                    append("已添加学生: " + nameField.getText());
                } catch (InvalidInputException ex) {
                    showError(ex.getMessage());
                }
            }
        });

        btnReserve.addActionListener(e -> {
            JTextField stuName = new JTextField();
            JTextField conName = new JTextField();
            JTextField roomId = new JTextField();
            JTextField start = new JTextField();
            Object[] msg = {
                    "学生姓名:", stuName,
                    "咨询师姓名:", conName,
                    "咨询室编号:", roomId,
                    "起始时间(yyyy-MM-dd HH:mm):", start
            };
            int opt = JOptionPane.showConfirmDialog(this, msg, "预约咨询", JOptionPane.OK_CANCEL_OPTION);
            if (opt == JOptionPane.OK_OPTION) {
                try {
                    String id = app.reserve(stuName.getText(), conName.getText(), roomId.getText(), start.getText());
                    append("预约成功, 记录 id=" + id);
                } catch (InvalidInputException ex) {
                    showError(ex.getMessage());
                }
            }
        });

        btnFinish.addActionListener(e -> {
            JTextField recId = new JTextField();
            JTextField end = new JTextField();
            JTextField question = new JTextField();
            JTextField result = new JTextField();
            Object[] msg = {
                    "ConsultRecord id:", recId,
                    "结束时间(yyyy-MM-dd HH:mm):", end,
                    "咨询问题:", question,
                    "咨询结论:", result
            };
            int opt = JOptionPane.showConfirmDialog(this, msg, "完成咨询", JOptionPane.OK_CANCEL_OPTION);
            if (opt == JOptionPane.OK_OPTION) {
                try {
                    app.finishConsult(recId.getText(), end.getText(), question.getText(), result.getText());
                    append("完成咨询, id=" + recId.getText());
                } catch (InvalidInputException ex) {
                    showError(ex.getMessage());
                }
            }
        });

        btnExport.addActionListener(e -> {
            String[] opts = {"JSON","XML","TXT"};
            String format = (String) JOptionPane.showInputDialog(this, "选择导出格式", "导出", JOptionPane.QUESTION_MESSAGE, null, opts, opts[0]);
            if (format != null) {
                JFileChooser fc = new JFileChooser();
                fc.setSelectedFile(new File("consult_records." + format.toLowerCase()));
                int ret = fc.showSaveDialog(this);
                if (ret == JFileChooser.APPROVE_OPTION) {
                    try {
                        app.exportRecords(format, fc.getSelectedFile().getAbsolutePath());
                        append("导出成功: " + fc.getSelectedFile().getAbsolutePath());
                    } catch (Exception ex) {
                        showError(ex.getMessage());
                    }
                }
            }
        });

        btnChart.addActionListener(e -> {
            ChartGUI chart = new ChartGUI(app);
            chart.setVisible(true);
        });
    }

    private void append(String s) {
        textArea.append(s + "\n\n");
    }

    private void showError(String s) {
        JOptionPane.showMessageDialog(this, s, "错误", JOptionPane.ERROR_MESSAGE);
    }

    public static void launch() {
        EventQueue.invokeLater(() -> {
            MainGUI gui = new MainGUI();
            gui.setVisible(true);
        });
    }
}
