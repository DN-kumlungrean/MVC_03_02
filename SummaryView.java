import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class SummaryView extends JFrame {
    private Control control;

    public SummaryView(Control control) {
        this.control = control;
        setTitle("Summary Dashboard");
        setSize(900, 600);
        setLayout(new GridLayout(2, 1)); //แบ่งหน้าจอเป็น 2 ส่วน บนและล่าง

        //ส่วนแรกตารางข่าว Panic (สีแดง)
        JPanel panicPanel = createTablePanel("PANIC Rumours (Critical Monitoring)", control.getPanicRumours(), Color.RED);
        add(panicPanel);

        //ส่วนที่ 2 ตารางข่าว Verified (สีเขียวเข้ม)
        JPanel verifiedPanel = createTablePanel("Verified / Fake Rumours", control.getVerifiedRumours(), Color.GREEN.darker());
        add(verifiedPanel);
    }

    //ฟังก์ชันช่วยสร้าง Panel ที่มีตาราง (จะได้ไม่ต้องเขียนโค้ดซ้ำ 2 รอบ)
    private JPanel createTablePanel(String title, List<Rumour> data, Color titleColor) {
        JPanel panel = new JPanel(new BorderLayout());
        
        //สร้างหัวข้อ
        JLabel header = new JLabel(title);
        header.setFont(new Font("SansSerif", Font.BOLD, 18));
        header.setForeground(titleColor);
        header.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // ระยะห่างขอบ
        
        //สร้างตาราง
        String[] cols = {"ID", "Title", "Source", "Status", "Report Count"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        
        //วน loop ข้อมูลที่ส่งเข้ามา ใส่ลงในตาราง
        for (Rumour r : data) {
            model.addRow(new Object[]{
                r.getId(), r.getTitle(), r.getSource(), r.getStatus(), control.getReportCount(r.getId())
            });
        }
        
        JTable table = new JTable(model);
        panel.add(header, BorderLayout.NORTH); //หัวข้ออยู่บน
        panel.add(new JScrollPane(table), BorderLayout.CENTER); //ตารางอยู่กลาง
        return panel;
    }
}
