package MVC.View;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class StudentManagement extends JFrame {
   public JTextField id, name, email;
   public JTextArea address;
   public JRadioButton male, female;
   public JComboBox<String> dept;
   public JCheckBox java, python, ai;
  public  DefaultTableModel model;

  public JButton addBtn,clearBtn,exitBtn;

    public StudentManagement() {
        setTitle("Student Management System");
        setSize(750, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10,10));
        setVisible(true);
        getContentPane().setBackground(new Color(245,245,245)); // light gray background

        // ---------- Menu Bar ----------
        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = new JMenu("File");
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(exitItem);

        JMenu helpMenu = new JMenu("Help");
        JMenuItem aboutItem = new JMenuItem("About");
        aboutItem.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "Student Management System\nVersion 1.0", "About", JOptionPane.INFORMATION_MESSAGE));
        helpMenu.add(aboutItem);

        menuBar.add(fileMenu);
        menuBar.add(helpMenu);
        setJMenuBar(menuBar);

        // ---------- Form Panel ----------
        JPanel form = new JPanel(new GridLayout(7,2,8,8));
        form.setBorder(new EmptyBorder(10,10,10,10));
        form.setBackground(Color.CYAN);

        Font labelFont = new Font("SansSerif", Font.BOLD, 14);

        form.add(createLabel("Student ID:", labelFont)); id = new JTextField(); form.add(styledField(id));
        form.add(createLabel("Name:", labelFont)); name = new JTextField(); form.add(styledField(name));
        form.add(createLabel("Email:", labelFont)); email = new JTextField(); form.add(styledField(email));

        form.add(createLabel("Gender:", labelFont));
        male = new JRadioButton("Male"); female = new JRadioButton("Female");
        male.setBackground(Color.WHITE); female.setBackground(Color.WHITE);
        ButtonGroup bg = new ButtonGroup(); bg.add(male); bg.add(female);
        JPanel gp = new JPanel(); gp.setBackground(Color.WHITE); gp.add(male); gp.add(female); form.add(gp);

        form.add(createLabel("Department:", labelFont));
        dept = new JComboBox<>(new String[]{"Select", "CS", "IT", "EE", "ME"});
        form.add(styledCombo(dept));

        form.add(createLabel("Courses:", labelFont));
        java = new JCheckBox("Java"); python = new JCheckBox("Python"); ai = new JCheckBox("AI");
        java.setBackground(Color.CYAN); python.setBackground(Color.CYAN); ai.setBackground(Color.CYAN);
        JPanel cp = new JPanel(); cp.setBackground(Color.CYAN); cp.add(java); cp.add(python); cp.add(ai); form.add(cp);

        form.add(createLabel("Address:", labelFont));
        address = new JTextArea(2,15); form.add(new JScrollPane(address));

        add(form, BorderLayout.NORTH);

        // ---------- Table ----------
        model = new DefaultTableModel(new String[]{"ID","Name","Email","Gender","Dept","Courses","Address"},0);
        JTable table = new JTable(model);
        table.setFont(new Font("SansSerif",Font.PLAIN,12));
        table.setRowHeight(22);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(new LineBorder(Color.BLACK));
        add(scroll, BorderLayout.CENTER);

        // ---------- Buttons ----------
        JPanel btns = new JPanel();
        btns.setBackground(Color.CYAN);
//        JButton addBtn = styledButton("Add", new Color(59, 89, 152), Color.WHITE);
        addBtn = new JButton("Add");
        clearBtn = styledButton("Clear", Color.GRAY, Color.WHITE);
        exitBtn = styledButton("Exit", Color.RED, Color.WHITE);
        btns.add(addBtn); btns.add(clearBtn); btns.add(exitBtn);
        add(btns, BorderLayout.SOUTH);

        // ---------- Actions ----------
        addBtn.addActionListener(e -> {
            String g = male.isSelected()? "Male" : female.isSelected()? "Female" : "";
            String c = (java.isSelected()? "Java " : "") + (python.isSelected()? "Python " : "") + (ai.isSelected()? "AI" : "");
            if(id.getText().isEmpty() || name.getText().isEmpty() || g.isEmpty() || dept.getSelectedIndex()==0)
                JOptionPane.showMessageDialog(this,"Please fill all required fields!");
            else {
                model.addRow(new Object[]{id.getText(), name.getText(), email.getText(), g, dept.getSelectedItem(), c, address.getText()});
                clearBtn.doClick();
            }
        });

        clearBtn.addActionListener(e -> {
            id.setText(""); name.setText(""); email.setText(""); address.setText("");
            male.setSelected(false); female.setSelected(false);
            dept.setSelectedIndex(0); java.setSelected(false); python.setSelected(false); ai.setSelected(false);
        });

        exitBtn.addActionListener(e -> System.exit(0));
    }

    private JLabel createLabel(String text, Font f) {
        JLabel l = new JLabel(text); l.setFont(f);
        return l;
    }

    private JTextField styledField(JTextField f) {
        f.setBorder(new LineBorder(Color.GRAY,1,true));
        return f;
    }

    private JComboBox<String> styledCombo(JComboBox<String> c) {
        c.setBackground(Color.WHITE); c.setForeground(Color.BLACK); return c;
    }

    private JButton styledButton(String text, Color bg, Color fg) {
        JButton b = new JButton(text); b.setBackground(bg); b.setForeground(fg);
        b.setFocusPainted(false); b.setFont(new Font("SansSerif",Font.BOLD,13));
        return b;
    }

    public static void main(String[] args) {

    }
}