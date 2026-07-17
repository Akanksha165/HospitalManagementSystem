package com.hospital;

import javax.swing.*;
import java.awt.*;

public class UpdateDoctorFrame extends JFrame {

    JTextField idField;
    JTextField nameField;
    JTextField specializationField;
    JTextField experienceField;

    public UpdateDoctorFrame() {

        setTitle("Update Doctor");

        setSize(450,400);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(5,2,10,10));

        panel.setBorder(BorderFactory.createEmptyBorder(
                20,20,20,20));

        panel.add(new JLabel("Doctor ID"));

        idField = new JTextField();
        panel.add(idField);

        panel.add(new JLabel("Doctor Name"));

        nameField = new JTextField();
        panel.add(nameField);

        panel.add(new JLabel("Specialization"));

        specializationField = new JTextField();
        panel.add(specializationField);

        panel.add(new JLabel("Experience"));

        experienceField = new JTextField();
        panel.add(experienceField);

        JButton updateButton = new JButton("Update Doctor");

        panel.add(new JLabel());

        panel.add(updateButton);

        add(panel);

        updateButton.addActionListener(e -> updateDoctor());

        setVisible(true);

    }

    private void updateDoctor(){

        try{

            Doctor doctor = new Doctor(

                    Integer.parseInt(idField.getText()),

                    nameField.getText(),

                    specializationField.getText(),

                    Integer.parseInt(experienceField.getText())

            );

            DoctorDAO.updateDoctor(doctor);

        }

        catch(Exception e){

            JOptionPane.showMessageDialog(
                    this,
                    "Please Enter Valid Details!"
            );

        }

    }

}