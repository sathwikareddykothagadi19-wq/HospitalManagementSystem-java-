import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.ArrayList;

// Parent Class
class Person {
    protected String name;
    protected int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

// Patient Class
class Patient extends Person {
    private int patientId;
    private String disease;

    public Patient(int patientId, String name, int age, String disease) {
        super(name, age);
        this.patientId = patientId;
        this.disease = disease;
    }

    public int getPatientId() {
        return patientId;
    }

    public String getDisease() {
        return disease;
    }
}

// Doctor Class
class Doctor extends Person {
    private int doctorId;
    private String specialization;

    public Doctor(int doctorId, String name, int age, String specialization) {
        super(name, age);
        this.doctorId = doctorId;
        this.specialization = specialization;
    }

    public int getDoctorId() {
        return doctorId;
    }

    public String getSpecialization() {
        return specialization;
    }
}

public class HospitalManagementSystem extends JFrame {

    // Collections
    ArrayList<Patient> patientList = new ArrayList<>();

    // JDBC
    Connection con;

    // Tabs
    JTabbedPane tabs;

    // Patient Registration Fields
    JTextField tfPid, tfPname, tfPage, tfDisease;

    // Appointment Fields
    JTextField tfAid, tfDoctor, tfDate;

    // Billing Fields
    JTextField tfBillId, tfAmount;

    // Medical Record Fields
    JTextField tfRecordId, tfRecord;

    JTextArea outputArea;

    public HospitalManagementSystem() {

        setTitle("Hospital Management System");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        tabs = new JTabbedPane();

        // ================= PATIENT PANEL =================

        JPanel patientPanel = new JPanel();
        patientPanel.setLayout(new GridLayout(6, 2));

        tfPid = new JTextField();
        tfPname = new JTextField();
        tfPage = new JTextField();
        tfDisease = new JTextField();

        JButton addPatientBtn = new JButton("Register Patient");

        patientPanel.add(new JLabel("Patient ID"));
        patientPanel.add(tfPid);

        patientPanel.add(new JLabel("Patient Name"));
        patientPanel.add(tfPname);

        patientPanel.add(new JLabel("Age"));
        patientPanel.add(tfPage);

        patientPanel.add(new JLabel("Disease"));
        patientPanel.add(tfDisease);

        patientPanel.add(addPatientBtn);

        tabs.add("Patient Registration", patientPanel);

        // ================= APPOINTMENT PANEL =================

        JPanel appointmentPanel = new JPanel();
        appointmentPanel.setLayout(new GridLayout(5, 2));

        tfAid = new JTextField();
        tfDoctor = new JTextField();
        tfDate = new JTextField();

        JButton bookBtn = new JButton("Book Appointment");

        appointmentPanel.add(new JLabel("Patient ID"));
        appointmentPanel.add(tfAid);

        appointmentPanel.add(new JLabel("Doctor Name"));
        appointmentPanel.add(tfDoctor);

        appointmentPanel.add(new JLabel("Appointment Date"));
        appointmentPanel.add(tfDate);

        appointmentPanel.add(bookBtn);

        tabs.add("Appointments", appointmentPanel);

        // ================= BILLING PANEL =================

        JPanel billingPanel = new JPanel();
        billingPanel.setLayout(new GridLayout(4, 2));

        tfBillId = new JTextField();
        tfAmount = new JTextField();

        JButton billBtn = new JButton("Generate Bill");

        billingPanel.add(new JLabel("Patient ID"));
        billingPanel.add(tfBillId);

        billingPanel.add(new JLabel("Amount"));
        billingPanel.add(tfAmount);

        billingPanel.add(billBtn);

        tabs.add("Billing", billingPanel);

        // ================= RECORD PANEL =================

        JPanel recordPanel = new JPanel();
        recordPanel.setLayout(new GridLayout(4, 2));

        tfRecordId = new JTextField();
        tfRecord = new JTextField();

        JButton saveRecordBtn = new JButton("Save Medical Record");

        recordPanel.add(new JLabel("Patient ID"));
        recordPanel.add(tfRecordId);

        recordPanel.add(new JLabel("Medical Record"));
        recordPanel.add(tfRecord);

        recordPanel.add(saveRecordBtn);

        tabs.add("Medical Records", recordPanel);

        // ================= OUTPUT AREA =================

        outputArea = new JTextArea();
        JScrollPane scroll = new JScrollPane(outputArea);

        add(tabs, BorderLayout.CENTER);
        add(scroll, BorderLayout.SOUTH);

        // ================= DATABASE =================

        connectDatabase();

        // ================= BUTTON ACTIONS =================

        addPatientBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                registerPatient();
            }
        });

        bookBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                bookAppointment();
            }
        });

        billBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                generateBill();
            }
        });

        saveRecordBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                saveMedicalRecord();
            }
        });

        setVisible(true);
    }

    // ================= DATABASE CONNECTION =================

    public void connectDatabase() {

    try {

        Class.forName("com.mysql.cj.jdbc.Driver");

        con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hospitaldb",
                "root",
                "sathwika2325#");

        System.out.println("Database Connected");

    } catch (Exception e) {
        e.printStackTrace();
    }
}

    // ================= PATIENT REGISTRATION =================

    public void registerPatient() {

        try {

            int id = Integer.parseInt(tfPid.getText());
            String name = tfPname.getText();
            int age = Integer.parseInt(tfPage.getText());
            String disease = tfDisease.getText();

            Patient p = new Patient(id, name, age, disease);

            patientList.add(p);

            String query = "INSERT INTO patients VALUES (?, ?, ?, ?)";

            PreparedStatement pst = con.prepareStatement(query);

            pst.setInt(1, id);
            pst.setString(2, name);
            pst.setInt(3, age);
            pst.setString(4, disease);

            pst.executeUpdate();

            outputArea.append("Patient Registered Successfully\n");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= APPOINTMENT =================

    public void bookAppointment() {

        try {

            int pid = Integer.parseInt(tfAid.getText());
            String doctor = tfDoctor.getText();
            String date = tfDate.getText();

            String query = "INSERT INTO appointments VALUES (?, ?, ?)";

            PreparedStatement pst = con.prepareStatement(query);

            pst.setInt(1, pid);
            pst.setString(2, doctor);
            pst.setString(3, date);

            pst.executeUpdate();

            outputArea.append("Appointment Booked Successfully\n");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= BILLING =================

    public void generateBill() {

        try {

            int pid = Integer.parseInt(tfBillId.getText());
            double amount = Double.parseDouble(tfAmount.getText());

            String query = "INSERT INTO billing VALUES (?, ?)";

            PreparedStatement pst = con.prepareStatement(query);

            pst.setInt(1, pid);
            pst.setDouble(2, amount);

            pst.executeUpdate();

            outputArea.append("Bill Generated Successfully\n");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= MEDICAL RECORD =================

    public void saveMedicalRecord() {

        try {

            int pid = Integer.parseInt(tfRecordId.getText());
            String record = tfRecord.getText();

            String query = "INSERT INTO records VALUES (?, ?)";

            PreparedStatement pst = con.prepareStatement(query);

            pst.setInt(1, pid);
            pst.setString(2, record);

            pst.executeUpdate();

            outputArea.append("Medical Record Saved Successfully\n");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= MAIN =================

    public static void main(String[] args) {

        new HospitalManagementSystem();
    }
}