package Quanlysinhvien;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;

public class StudentForm extends JFrame {
    ArrayList<Student> list = new ArrayList<>();
    DefaultTableModel model;
    JTextField txtID = new JTextField();
    JTextField txtName = new JTextField();
    JTextField txtClass = new JTextField();
    JTable table = new JTable();

    public StudentForm() {
        setTitle("Quản lý sinh viên");
        setSize(600,400);
        setLayout(null);

        // Labels
        addLabel("ID:",20,20); addLabel("Tên:",20,60); addLabel("Lớp:",20,100);
        // Textfields
        txtID.setBounds(80,20,150,30); add(txtID);
        txtName.setBounds(80,60,150,30); add(txtName);
        txtClass.setBounds(80,100,150,30); add(txtClass);

        // Buttons
        JButton btnAdd = new JButton("Thêm"); btnAdd.setBounds(250,20,100,30); add(btnAdd);
        JButton btnEdit = new JButton("Sửa"); btnEdit.setBounds(250,60,100,30); add(btnEdit);
        JButton btnDelete = new JButton("Xóa"); btnDelete.setBounds(250,100,100,30); add(btnDelete);
        JButton btnSearch = new JButton("Tìm"); btnSearch.setBounds(360,20,100,30); add(btnSearch);
        JButton btnAbout = new JButton("About"); btnAbout.setBounds(360,60,100,30); add(btnAbout);

        // Table
        model = new DefaultTableModel(new String[]{"ID","Tên","Lớp"},0);
        table.setModel(model);
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(20,150,540,200); add(sp);

        // Actions
        btnAdd.addActionListener(e -> addStudent());
        btnEdit.addActionListener(e -> editStudent());
        btnDelete.addActionListener(e -> deleteStudent());
        btnSearch.addActionListener(e -> searchStudent());
       btnAbout.addActionListener(e -> new AboutForm().setVisible(true));

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    void addLabel(String text,int x,int y){
        JLabel l = new JLabel(text); l.setBounds(x,y,60,30); add(l);
    }

    void addStudent(){
        if(txtID.getText().isEmpty()) return;
        list.add(new Student(txtID.getText(),txtName.getText(),txtClass.getText()));
        loadTable();
    }

    void editStudent(){
        for(Student s:list){
            if(s.getId().equals(txtID.getText())){
                s.setName(txtName.getText());
                s.setClazz(txtClass.getText());
                break;
            }
        }
        loadTable();
    }

    void deleteStudent(){
        list.removeIf(s->s.getId().equals(txtID.getText()));
        loadTable();
    }

    void searchStudent(){
        model.setRowCount(0);
        for(Student s:list){
            if(s.getId().contains(txtID.getText()) || s.getName().contains(txtName.getText())){
                model.addRow(new Object[]{s.getId(),s.getName(),s.getClazz()});
            }
        }
    }

    void loadTable(){
        model.setRowCount(0);
        for(Student s:list){
            model.addRow(new Object[]{s.getId(),s.getName(),s.getClazz()});
        }
    }
}
