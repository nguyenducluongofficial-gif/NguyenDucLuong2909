package Quanlysinhvien;

import javax.swing.*;

public class AboutForm extends JFrame {
    public AboutForm(){
        setTitle("Giới thiệu");
        setSize(300,150);
        setLayout(null);
        JLabel l = new JLabel("Phần mềm QLSV - Nguyễn Đức Lượng",SwingConstants.CENTER);
        l.setBounds(0,30,300,50);
        add(l);
        setLocationRelativeTo(null);
    }
}
