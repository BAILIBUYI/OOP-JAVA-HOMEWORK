package com.example.ui;

import com.example.service.StatisticsService;
import com.example.system.AppSystem;
import com.example.model.ConsultRecord;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Map;

public class ChartGUI extends JFrame {

    private AppSystem app;

    public ChartGUI(AppSystem app) {
        this.app = app;
        setTitle("统计图表");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        initUI();
    }

    private void initUI() {
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnBar = new RoundButton("咨询师柱状图");
        JButton btnPie = new RoundButton("房间饼图");
        JButton btnLine = new RoundButton("日期趋势图");
        top.add(btnBar); top.add(btnPie); top.add(btnLine);

        JPanel chartContainer = new JPanel(new BorderLayout());
        chartContainer.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        btnBar.addActionListener(e -> {
            Map<String, Integer> map = StatisticsService.countByConsultant(app.getRecords());
            chartContainer.removeAll();
            chartContainer.add(new BarChartPanel(map, "咨询师预约次数"), BorderLayout.CENTER);
            chartContainer.revalidate(); chartContainer.repaint();
        });

        btnPie.addActionListener(e -> {
            Map<String, Integer> map = StatisticsService.countByRoom(app.getRecords());
            chartContainer.removeAll();
            chartContainer.add(new PieChartPanel(map, "咨询室使用占比"), BorderLayout.CENTER);
            chartContainer.revalidate(); chartContainer.repaint();
        });

        btnLine.addActionListener(e -> {
            Map<String, Integer> map = StatisticsService.countByDay(app.getRecords());
            chartContainer.removeAll();
            chartContainer.add(new LineChartPanel(map, "每日预约趋势"), BorderLayout.CENTER);
            chartContainer.revalidate(); chartContainer.repaint();
        });

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(top, BorderLayout.NORTH);
        getContentPane().add(chartContainer, BorderLayout.CENTER);

        btnBar.doClick();
    }

    static class BarChartPanel extends JPanel {
        private Map<String, Integer> map;
        private String title;
        public BarChartPanel(Map<String, Integer> map, String title) {
            this.map = map;
            this.title = title;
        }
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (map == null || map.isEmpty()) {
                g.drawString("无数据", getWidth()/2-20, getHeight()/2);
                return;
            }
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth(), h = getHeight();
            g2.setFont(new Font("SansSerif", Font.BOLD, 16));
            g2.drawString(title, 10, 20);

            int left = 60, bottom = h - 60;
            int max = map.values().stream().max(Integer::compareTo).orElse(1);
            int barWidth = Math.max(20, (w - left - 40) / Math.max(1, map.size()));

            int i=0;
            for (Map.Entry<String, Integer> e : map.entrySet()) {
                int x = left + i * barWidth + 10;
                int barH = (int)((double)e.getValue()/max * (h - 140));
                int y = bottom - barH;
                g2.setColor(new Color(66,133,244));
                g2.fillRect(x, y, barWidth-20, barH);
                g2.setColor(Color.BLACK);
                g2.drawString(e.getKey(), x, bottom + 15);
                g2.drawString(String.valueOf(e.getValue()), x, y - 6);
                i++;
            }
            g2.drawLine(left-10, bottom, w-20, bottom);
        }
    }

    static class PieChartPanel extends JPanel {
        private Map<String, Integer> map;
        private String title;
        public PieChartPanel(Map<String, Integer> map, String title) {
            this.map = map; this.title = title;
        }
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (map == null || map.isEmpty()) {
                g.drawString("无数据", getWidth()/2-20, getHeight()/2);
                return;
            }
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth(), h = getHeight();
            g2.setFont(new Font("SansSerif", Font.BOLD, 16));
            g2.drawString(title, 10, 20);

            int total = map.values().stream().mapToInt(Integer::intValue).sum();
            int size = Math.min(w, h) - 120;
            int x = 30, y = 40;
            int start = 0;
            int idx = 0;
            Color[] colors = {new Color(66,133,244), new Color(240,163,10), new Color(52,168,83), new Color(234,67,53), new Color(153,102,255)};
            for (Map.Entry<String, Integer> e : map.entrySet()) {
                int angle = (int)Math.round(360.0 * e.getValue() / total);
                g2.setColor(colors[idx % colors.length]);
                g2.fillArc(x, y, size, size, start, angle);
                g2.fillRect(x + size + 20, y + idx*20, 12, 12);
                g2.setColor(Color.BLACK);
                g2.drawString(e.getKey() + " (" + e.getValue() + ")", x + size + 40, y + idx*20+10);
                start += angle;
                idx++;
            }
        }
    }

    static class LineChartPanel extends JPanel {
        private Map<String, Integer> map;
        private String title;
        public LineChartPanel(Map<String, Integer> map, String title) {
            this.map = map; this.title = title;
        }
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (map == null || map.isEmpty()) {
                g.drawString("无数据", getWidth()/2-20, getHeight()/2);
                return;
            }
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth(), h = getHeight();
            g2.setFont(new Font("SansSerif", Font.BOLD, 16));
            g2.drawString(title, 10, 20);

            int left = 60, bottom = h - 60;
            int plotW = w - left - 40;
            int plotH = h - 140;
            int n = map.size();
            int max = map.values().stream().max(Integer::compareTo).orElse(1);

            int i = 0;
            int prevX = 0, prevY = 0;
            for (Map.Entry<String, Integer> e : map.entrySet()) {
                int x = left + (int)((double)i/(n-1) * plotW);
                int y = bottom - (int)((double)e.getValue()/max * plotH);
                g2.setColor(new Color(66,133,244));
                g2.fillOval(x-4, y-4, 8, 8);
                if (i > 0) {
                    g2.setStroke(new BasicStroke(2f));
                    g2.drawLine(prevX, prevY, x, y);
                }
                g2.setColor(Color.BLACK);
                g2.drawString(String.valueOf(e.getValue()), x-6, y-8);
                g2.drawString(e.getKey(), x-20, bottom + 15);
                prevX = x; prevY = y;
                i++;
            }
            g2.drawLine(left-10, bottom, left-10, bottom - plotH);
        }
    }
}
