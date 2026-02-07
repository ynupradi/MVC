package View;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import javax.swing.*;

public class MainView {
    JFrame Mframe;
    JButton assignResi, register, report;
    public MainView() {
        Mframe = new JFrame();
        Mframe.setSize(600,500);
        Mframe.setDefaultCloseOperation(Mframe.EXIT_ON_CLOSE);
        Mframe.setLayout(new GridLayout(3,1,10,10));

        button();
        Mframe.setVisible(true);
    }


    public void button() {
        assignResi = new JButton("Residense");
        register = new JButton("Register");
        report = new JButton("Report");

        assignResi.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            new AssignResidencePage();
        }
        });

        register.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            new RegisterPage();
        }
        });

        report.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            new ReportPage();
        }
        });

        Mframe.add(assignResi);
        Mframe.add(register);
        Mframe.add(report);
    }
}
