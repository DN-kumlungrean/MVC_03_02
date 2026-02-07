import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class RumourListView extends JFrame {
    private Control control;
    private JTable table;
    private DefaultTableModel tableModel;
    private JComboBox<String> userCombo; //ช่องสำหรับสลับผู้ใช้งาน

    public RumourListView(Control control) {
        this.control = control;
        setTitle("Rumour Tracking System - List View");
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        //ส่วนหัวด้านบน: แสดงผู้ใช้งานปัจจุบันและปุ่มสลับ
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.add(new JLabel("Login as: "));
        userCombo = new JComboBox<>();
        for (User u : control.getAllUsers()) {
            userCombo.addItem(u.getName() + " (" + u.getRole() + ")");
        }
        userCombo.addActionListener(e -> {
            int idx = userCombo.getSelectedIndex();
            control.setCurrentUser(control.getAllUsers().get(idx));
        });
        topPanel.add(userCombo);
        topPanel.setBorder(BorderFactory.createTitledBorder("User Simulation"));
        add(topPanel, BorderLayout.NORTH);

        //ตารางแสดงข้อมูล
        String[] columns = {"ID", "Title", "Source", "Credibility Score", "Status", "Report Count"};
        tableModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int col) { return false; }
        };
        table = new JTable(tableModel);
        
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    openDetail();
                }
            }
        });

        add(new JScrollPane(table), BorderLayout.CENTER);

        //แถบปุ่มด้านล่าง
        JPanel btnPanel = new JPanel();
        JButton btnPost = new JButton("Post New Rumour"); // ปุ่มสร้างข่าวใหม่
        JButton btnDetail = new JButton("View Detail");
        JButton btnSummary = new JButton("Summary View");
        JButton btnRefresh = new JButton("Refresh");

        //กำหนดการทำงานของปุ่มต่างๆ
        btnPost.addActionListener(e -> openPostRumourDialog());
        btnDetail.addActionListener(e -> openDetail());
        btnSummary.addActionListener(e -> new SummaryView(control).setVisible(true));
        btnRefresh.addActionListener(e -> refreshData());

        btnPanel.add(btnRefresh);
        btnPanel.add(btnPost); //เพิ่มปุ่มสร้างข่าวลงใน Panel
        btnPanel.add(btnDetail);
        btnPanel.add(btnSummary);
        add(btnPanel, BorderLayout.SOUTH);

        refreshData();
    }

    public void refreshData() {
        tableModel.setRowCount(0);
        for (Rumour r : control.getAllRumoursSorted()) {
            tableModel.addRow(new Object[]{
                r.getId(), r.getTitle(), r.getSource(), 
                r.getCredibilityScore(), r.getStatus(), 
                control.getReportCount(r.getId())
            });
        }
    }

    //เปิดหน้าต่างกรอกข้อมูลข่าวลือใหม่
    private void openPostRumourDialog() {
        new PostRumourView(control, this).setVisible(true);
    }

    private void openDetail() {
        int row = table.getSelectedRow();
        if (row != -1) {
            String id = (String) tableModel.getValueAt(row, 0);
            Rumour r = control.getRumourById(id);
            new RumourDetailView(control, r, this).setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "Please select a rumour from the list.");
        }
    }
}