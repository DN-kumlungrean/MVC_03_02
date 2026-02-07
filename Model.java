import java.util.*;

public class Model {
    private List<Rumour> rumours = new ArrayList<>();
    private List<Report> reports = new ArrayList<>();
    private List<User> users = new ArrayList<>();

    public Model() {
        initializeData();
    }

    private void initializeData() {
        //สร้างข้อมูลผู้ใช้งาน 10 คนตามเงื่อนไข โดยมีทั้งประชาชนทั่วไปและผู้ตรวจสอบ
        users.add(new User("U001", "Taylor Swine", "General"));
        users.add(new User("U002", "Angelani Jiloe", "General"));
        users.add(new User("U003", "Seekay Jeong", "Inspector")); // ผู้ตรวจสอบ
        users.add(new User("U004", "Weerawut Walastable", "General"));
        users.add(new User("U005", "Thatri Facejing", "General"));
        users.add(new User("U006", "Manee Meeta", "General"));
        users.add(new User("U007", "Piti Porjai", "General"));
        users.add(new User("U008", "Chujai Faidee", "General"));
        users.add(new User("U009", "Kaew Klahan", "General"));
        users.add(new User("U010", "Wannee Wandeenaja", "Inspector")); // ผู้ตรวจสอบ

        //สร้างข้อมูลข่าวลือตั้งต้นจำนวน 8 ข่าวตามเงื่อนไข
        rumours.add(new Rumour("10000001", "Lime soda cures cancer immediately", "Line Group", new Date(), 60));
        rumours.add(new Rumour("10000002", "Dam collapse! Bangkok flooding in 2 hours", "Facebook", new Date(), 90)); 
        rumours.add(new Rumour("10000003", "Govt distributes 10,000 digital coins tomorrow", "Twitter", new Date(), 70));
        rumours.add(new Rumour("10000004", "Eating burnt durian reduces fat", "TikTok", new Date(), 30));
        rumours.add(new Rumour("10000005", "Alien found walking at Chatuchak market", "Instagram", new Date(), 10));
        rumours.add(new Rumour("10000006", "Major bank going bankrupt, withdraw cash now", "Webboard", new Date(), 85)); 
        rumours.add(new Rumour("10000007", "Drinking urine cures all diseases", "Line Group", new Date(), 40));
        rumours.add(new Rumour("10000008", "Public holidays extended to 10 days next month", "Facebook Share", new Date(), 50));

        //จำลองสถานการณ์ข่าว Panic โดยการเพิ่มรายงานเข้าไปจำนวนมาก
        Rumour panicRumour1 = getRumourById("10000002");
        panicRumour1.setStatus("Panic");
        for(int i=1; i<=6; i++) { 
            reports.add(new Report("R00"+i, "10000002", "U00"+i, new Date(), "Incitement"));
        }

        Rumour panicRumour2 = getRumourById("10000006");
        panicRumour2.setStatus("Panic");
        for(int i=4; i<=9; i++) {
            reports.add(new Report("R0"+i, "10000006", "U00"+i, new Date(), "Fake"));
        }

        //กำหนดสถานะข่าวที่ถูกตรวจสอบแล้ว
        getRumourById("10000001").setStatus("Fake"); 
        getRumourById("10000003").setStatus("Verified");

        //เพิ่มรายงานสำหรับข่าวปกติทั่วไป
        reports.add(new Report("R99", "10000004", "U001", new Date(), "Distortion"));
    }

    public List<Rumour> getRumours() { return rumours; }
    public List<Report> getReports() { return reports; }
    public List<User> getUsers() { return users; }

    public Rumour getRumourById(String id) {
        return rumours.stream().filter(r -> r.getId().equals(id)).findFirst().orElse(null);
    }
    
    public int getReportCount(String rumourId) {
        return (int) reports.stream().filter(r -> r.getRumourId().equals(rumourId)).count();
    }

    //ฟังก์ชันสำหรับเพิ่มข่าวใหม่ลงในระบบ
    public void addRumour(Rumour newRumour) {
        rumours.add(newRumour);
    }
}

class Rumour {
    private String id;
    private String title;
    private String source;
    private Date createdDate;
    private int credibilityScore;
    private String status; // มี 4 แบบ Normal, Panic, Verified, Fake

    public Rumour(String id, String title, String source, Date createdDate, int credibilityScore) {
        this.id = id;
        this.title = title;
        this.source = source;
        this.createdDate = createdDate;
        this.credibilityScore = credibilityScore;
        this.status = "Normal";
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getSource() { return source; }
    public int getCredibilityScore() { return credibilityScore; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

class Report {
    private String reportId;
    private String rumourId;
    private String userId;
    private Date reportDate;
    private String reportType;

    public Report(String reportId, String rumourId, String userId, Date reportDate, String reportType) {
        this.reportId = reportId;
        this.rumourId = rumourId;
        this.userId = userId;
        this.reportDate = reportDate;
        this.reportType = reportType;
    }
    public String getRumourId() { return rumourId; }
    public String getUserId() { return userId; }
}

class User {
    private String userId;
    private String name;
    private String role; //General หรือ Inspector

    public User(String userId, String name, String role) {
        this.userId = userId;
        this.name = name;
        this.role = role;
    }
    public String getUserId() { return userId; }
    public String getName() { return name; }
    public String getRole() { return role; }
}