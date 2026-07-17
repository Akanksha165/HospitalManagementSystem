package com.hospital;

import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {

    public DashboardFrame() {

        setTitle("Hospital Management System");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setBackground(new Color(245,248,250));
        setLayout(new BorderLayout(20,20));

        // ================= DATABASE COUNTS =================

        int patientCount = DashboardDAO.getPatientCount();
        int doctorCount = DashboardDAO.getDoctorCount();
        int appointmentCount = DashboardDAO.getAppointmentCount();
        int billCount = DashboardDAO.getBillCount();

        // ================= TITLE =================

        JPanel topPanel = new JPanel();
        topPanel.setBackground(new Color(245,248,250));
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("🏥 Hospital Management System");
        title.setFont(new Font("Segoe UI", Font.BOLD,34));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Welcome, Administrator");
        subtitle.setFont(new Font("Segoe UI",Font.PLAIN,18));
        subtitle.setForeground(Color.GRAY);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        topPanel.add(Box.createVerticalStrut(10));
        topPanel.add(title);
        topPanel.add(Box.createVerticalStrut(8));
        topPanel.add(subtitle);
        topPanel.add(Box.createVerticalStrut(10));

        // ================= STATISTICS =================

        JPanel statsPanel = new JPanel(new GridLayout(1,4,20,20));
        statsPanel.setBackground(new Color(245,248,250));
        statsPanel.setBorder(BorderFactory.createEmptyBorder(0,60,10,60));

        statsPanel.add(new StatisticCard("👤","Patients",patientCount));
        statsPanel.add(new StatisticCard("👨‍⚕️","Doctors",doctorCount));
        statsPanel.add(new StatisticCard("📅","Appointments",appointmentCount));
        statsPanel.add(new StatisticCard("💰","Bills",billCount));

        JPanel northPanel = new JPanel(new BorderLayout());
        northPanel.setBackground(new Color(245,248,250));

        northPanel.add(topPanel,BorderLayout.NORTH);
        northPanel.add(statsPanel,BorderLayout.CENTER);

        add(northPanel,BorderLayout.NORTH);

        // ================= BUTTONS =================

        JButton addPatient = new JButton("➕ Add Patient");
        JButton viewPatients = new JButton("👁 View Patients");
        JButton updatePatient = new JButton("🔍 update Patient");


        JButton addDoctor = new JButton("➕ Add Doctor");
        JButton viewDoctors = new JButton("👁 View Doctors");
        JButton updateDoctor = new JButton("✏ Update Doctor");

        JButton addAppointment = new JButton("📅 Book Appointment");
        JButton viewAppointments = new JButton("📋 View Appointments");
        JButton updateAppointment = new JButton("✏ Update Appointment");

        JButton generateBill = new JButton("💰 Generate Bill");
        JButton viewBills = new JButton("🧾 View Bills");
        JButton updateBill = new JButton("✏ Update Bill");


        addPatient.addActionListener(e -> new AddPatientFrame());
        viewPatients.addActionListener(e -> new ViewPatientFrame());
        updatePatient.addActionListener(e -> new UpdatePatientFrame());

        addDoctor.addActionListener(e -> new AddDoctorFrame());
        viewDoctors.addActionListener(e -> new ViewDoctorFrame());
        updateDoctor.addActionListener(e -> new UpdateDoctorFrame());

        addAppointment.addActionListener(e -> new AddAppointmentFrame());
        viewAppointments.addActionListener(e -> new ViewAppointmentFrame());
        updateAppointment.addActionListener(e -> new UpdateAppointmentFrame());


        generateBill.addActionListener(e -> new GenerateBillFrame());
        viewBills.addActionListener(e -> new ViewBillFrame());
        updateBill.addActionListener(e -> new UpdateBillFrame());
        // ================= UPDATE ACTIONS =================






        //updateBill.addActionListener(e -> new UpdateBillFrame());

        // ================= MODULE CARDS =================

        ModuleCard patientCard = new ModuleCard(
                "PATIENT MODULE",
                "👤",
                addPatient,
                viewPatients,
                updatePatient
        );

        ModuleCard doctorCard = new ModuleCard(
                "DOCTOR MODULE",
                "👨‍⚕️",
                addDoctor,
                viewDoctors,
                updateDoctor
        );

        ModuleCard appointmentCard = new ModuleCard(
                "APPOINTMENT MODULE",
                "📅",
                addAppointment,
                viewAppointments,
                updateAppointment
        );
        ModuleCard billingCard = new ModuleCard(
                "BILLING MODULE",
                "💰",
                generateBill,
                viewBills,
                updateBill
        );

        // ================= CARD LAYOUT =================
// ================= CARD LAYOUT =================

        JPanel cardsPanel = new JPanel(new GridBagLayout());
        cardsPanel.setBackground(new Color(245,248,250));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(30,30,30,30);
        gbc.anchor = GridBagConstraints.CENTER;

        gbc.gridx = 0;
        gbc.gridy = 0;
        cardsPanel.add(patientCard, gbc);

        gbc.gridx = 1;
        cardsPanel.add(doctorCard, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        cardsPanel.add(appointmentCard, gbc);

        gbc.gridx = 1;
        cardsPanel.add(billingCard, gbc);

// Make the panel taller so more modules can be added
        cardsPanel.setPreferredSize(new Dimension(1200, 1200));

// Scroll Pane
        JScrollPane scrollPane = new JScrollPane(cardsPanel);

        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        scrollPane.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        scrollPane.getViewport().setBackground(new Color(245,248,250));

        add(scrollPane, BorderLayout.CENTER);

        // ================= EXIT BUTTON =================

        JButton exit = new JButton("Exit");

        exit.setPreferredSize(new Dimension(180,50));
        exit.setFont(new Font("Segoe UI",Font.BOLD,17));
        exit.setBackground(new Color(220,53,69));
        exit.setForeground(Color.WHITE);
        exit.setFocusPainted(false);
        exit.setCursor(new Cursor(Cursor.HAND_CURSOR));

        exit.addActionListener(e -> System.exit(0));

        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(new Color(245,248,250));
        bottomPanel.add(exit);

        add(bottomPanel,BorderLayout.SOUTH);

        setVisible(true);

    }

}