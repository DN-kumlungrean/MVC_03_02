import javax.swing.*;
import java.awt.*;

public class RumourDetailView extends JFrame {
    private Control control;
    private Rumour rumour;
    private RumourListView parentView;
    private JLabel lblStatus;
    private JLabel lblCount;

    public RumourDetailView(Control control, Rumour rumour, RumourListView parentView) {
        this.control = control;
        this.rumour = rumour;
        this.parentView = parentView;

        setTitle("Rumour Detail: " + rumour.getId());
        setSize(600, 500);
        setLayout(new GridLayout(8, 2, 10, 10));

        add(new JLabel("  Title:"));
        add(new JLabel(rumour.getTitle()));

        add(new JLabel("  Source:"));
        add(new JLabel(rumour.getSource()));

        add(new JLabel("  Credibility Score:"));
        add(new JLabel(String.valueOf(rumour.getCredibilityScore())));

        add(new JLabel("  Current Status:"));
        lblStatus = new JLabel(rumour.getStatus());
        lblStatus.setForeground(Color.BLUE);
        lblStatus.setFont(new Font("SansSerif", Font.BOLD, 14));
        add(lblStatus);

        add(new JLabel("  Total Reports:"));
        lblCount = new JLabel(String.valueOf(control.getReportCount(rumour.getId())));
        add(lblCount);

        //ส่วนแสดงผลผู้ใช้งานปัจจุบัน
        add(new JLabel("  Your Role:"));
        User currentUser = control.getCurrentUser();
        JLabel lblRole = new JLabel(currentUser.getRole() + " (" + currentUser.getName() + ")");
        lblRole.setForeground(Color.RED);
        add(lblRole);

        //ปุ่ม Action จะเปลี่ยนไปตามบทบาทของผู้ใช้งาน
        add(new JLabel("  Actions:"));
        if (currentUser.getRole().equals("Inspector")) {
            //ถ้าเป็นผู้ตรวจสอบ จะเห็นปุ่ม Verify
            JButton btnVerify = new JButton("Verify / Close Case");
            btnVerify.addActionListener(e -> performVerification());
            add(btnVerify);
        } else {
            //ถ้าเป็นคนทั่วไป จะเห็นปุ่ม Report
            JButton btnReport = new JButton("Report (Flag this rumour)");
            btnReport.addActionListener(e -> performReport());
            add(btnReport);
        }

        JButton btnClose = new JButton("Close");
        btnClose.addActionListener(e -> dispose());
        add(btnClose);
    }

    //ฟังก์ชันสำหรับคนทั่วไปกด Report
    private void performReport() {
        String[] types = {"Distortion", "Incitement", "Fake Information"};
        String type = (String) JOptionPane.showInputDialog(this, 
                "Select Report Type:", "Report Rumour", 
                JOptionPane.QUESTION_MESSAGE, null, types, types[0]);

        if (type != null) {
            boolean success = control.reportRumour(rumour.getId(), type);
            if (success) {
                updateView();
            }
        }
    }

    //ฟังก์ชันสำหรับ Inspector กด Verify
    private void performVerification() {
        String[] options = {"Verified (True Info)", "Fake (False Info)"};
        int choice = JOptionPane.showOptionDialog(this, 
                "As an Inspector, please verify this rumour status:", 
                "Inspector Verification",
                JOptionPane.DEFAULT_OPTION, JOptionPane.WARNING_MESSAGE,
                null, options, options[0]);

        if (choice == 0) {
            control.verifyRumour(rumour.getId(), "Verified");
            updateView();
        } else if (choice == 1) {
            control.verifyRumour(rumour.getId(), "Fake");
            updateView();
        }
    }

    private void updateView() {
        lblStatus.setText(rumour.getStatus());
        lblCount.setText(String.valueOf(control.getReportCount(rumour.getId())));
        parentView.refreshData();
    }
}
