import javax.swing.*;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

public class Control {
    private Model model;
    private User currentUser; //ตัวแปรเก็บผู้ใช้งานที่ล็อกอินอยู่ปัจจุบัน
    private static final int PANIC_THRESHOLD = 5;

    public Control(Model model) {
        this.model = model;
        this.currentUser = model.getUsers().get(0); //ค่าเริ่มต้นให้เป็น User คนแรก
    }

    //ฟังก์ชันเปลี่ยนผู้ใช้งานเพื่อทดสอบระบบตามบทบาท
    public void setCurrentUser(User user) {
        this.currentUser = user;
    }

    public User getCurrentUser() {
        return this.currentUser;
    }
    
    public List<User> getAllUsers() {
        return model.getUsers();
    }

    public List<Rumour> getAllRumoursSorted() {
        List<Rumour> list = model.getRumours();
        list.sort((r1, r2) -> Integer.compare(r2.getCredibilityScore(), r1.getCredibilityScore()));
        return list;
    }

    public Rumour getRumourById(String id) {
        return model.getRumourById(id);
    }

    public int getReportCount(String rumourId) {
        return model.getReportCount(rumourId);
    }

    //ฟังก์ชันสำหรับผู้ใช้งานทั่วไปรายงานข่าวลือใหม่เข้าระบบ
    public void createNewRumour(String title, String source) {
        String newId = String.valueOf(System.currentTimeMillis()); //สร้าง ID อัตโนมัติ
        Rumour r = new Rumour(newId, title, source, new Date(), 50); //คะแนนเริ่มต้น 50
        model.addRumour(r);
        JOptionPane.showMessageDialog(null, "New rumour has been posted successfully.");
    }

    //ฟังก์ชันสำหรับการรายงานข่าวซ้ำ
    public boolean reportRumour(String rumourId, String reportType) {
        Rumour rumour = model.getRumourById(rumourId);

        //ตรวจสอบว่าข่าวถูกยืนยันสถานะไปแล้วหรือเปล่า
        if (rumour.getStatus().equals("Verified") || rumour.getStatus().equals("Fake")) {
            JOptionPane.showMessageDialog(null, "This rumour is already verified/closed. No further reports allowed.");
            return false;
        }

        //ตรวจสอบว่าผู้ใช้คนนี้เคยรายงานไปแล้วหรือเปล่า
        boolean alreadyReported = model.getReports().stream()
                .anyMatch(r -> r.getRumourId().equals(rumourId) && r.getUserId().equals(currentUser.getUserId()));

        if (alreadyReported) {
            JOptionPane.showMessageDialog(null, "You have already reported this rumour.");
            return false;
        }

        String newReportId = "R-" + System.currentTimeMillis();
        Report newReport = new Report(newReportId, rumourId, currentUser.getUserId(), new Date(), reportType);
        model.getReports().add(newReport);

        //ตรวจสอบเงื่อนไข Panic
        int count = model.getReportCount(rumourId);
        if (count >= PANIC_THRESHOLD && rumour.getStatus().equals("Normal")) {
            rumour.setStatus("Panic");
            JOptionPane.showMessageDialog(null, "WARNING! High report volume detected. Status changed to PANIC.");
        } else {
            JOptionPane.showMessageDialog(null, "Report submitted successfully.");
        }
        return true;
    }

    //ฟังก์ชันสำหรับผู้ตรวจสอบทำการยืนยันสถานะข่าว
    public void verifyRumour(String rumourId, String newStatus) {
        Rumour rumour = model.getRumourById(rumourId);
        rumour.setStatus(newStatus); //เปลี่ยนสถานะเป็น Verified หรือ Fake
        JOptionPane.showMessageDialog(null, "Rumour status updated to: " + newStatus);
    }

    public List<Rumour> getPanicRumours() {
        return model.getRumours().stream()
                .filter(r -> r.getStatus().equals("Panic"))
                .collect(Collectors.toList());
    }

    public List<Rumour> getVerifiedRumours() {
        return model.getRumours().stream()
                .filter(r -> r.getStatus().equals("Verified") || r.getStatus().equals("Fake"))
                .collect(Collectors.toList());
    }
}