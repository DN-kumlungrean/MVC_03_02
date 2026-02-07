import javax.swing.*;
import java.awt.*;

public class PostRumourView extends JFrame {
    private Control control;
    private RumourListView parentView;
    private JTextField txtTitle;
    private JTextField txtSource;

    public PostRumourView(Control control, RumourListView parentView) {
        this.control = control;
        this.parentView = parentView;

        setTitle("Post New Rumour");
        setSize(400, 300);
        setLayout(new GridLayout(4, 1, 10, 10));
        
        //เฉพาะ User ทั่วไปควรรายงานข่าวใหม่ได้
        //ในที่นี้ให้ทุกคนรายงานได้ แต่จะอิง User ปัจจุบัน
        
        JPanel p1 = new JPanel(new FlowLayout());
        p1.add(new JLabel("Rumour Title: "));
        txtTitle = new JTextField(20);
        p1.add(txtTitle);
        add(p1);

        JPanel p2 = new JPanel(new FlowLayout());
        p2.add(new JLabel("Source (URL/Place): "));
        txtSource = new JTextField(20);
        p2.add(txtSource);
        add(p2);

        JButton btnSubmit = new JButton("Submit Rumour");
        btnSubmit.addActionListener(e -> submit());
        add(btnSubmit);

        add(new JLabel("Posting as: " + control.getCurrentUser().getName(), SwingConstants.CENTER));
    }

    private void submit() {
        String title = txtTitle.getText().trim();
        String source = txtSource.getText().trim();

        if (title.isEmpty() || source.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.");
            return;
        }

        control.createNewRumour(title, source);
        parentView.refreshData();
        dispose();
    }
}
