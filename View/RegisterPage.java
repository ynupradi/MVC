package View;

import javax.swing.*;

import Model.CitizensDatabase;
import Model.CitizensType;

import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class RegisterPage {
    JFrame Rframe;
    JPanel topPanel,filterPanel;
    JPanel midPanel,citizPanel;
    JButton showFilterBtn;
    public RegisterPage() {
        Rframe = new JFrame("Register Page");
        Rframe.setSize(600,500);
        Rframe.setDefaultCloseOperation(Rframe.EXIT_ON_CLOSE);
        Rframe.setLayout(new BorderLayout(10,10));


        citizPanel = new JPanel(new GridLayout(0,5,5,5));

        JScrollPane scrollPane = new JScrollPane(citizPanel);
        Rframe.add(scrollPane, BorderLayout.CENTER);

        // top = filter
        filterTypeCitizen();
        Rframe.add(topPanel, BorderLayout.NORTH);

        // Rframe.add(midPanel,BorderLayout.CENTER);

        Rframe.setVisible(true);
    }

    public void filterTypeCitizen() {
        CitizensType[] type = {CitizensType.NORMAL,CitizensType.RISK,CitizensType.VIP};
        JComboBox<CitizensType> comboBox = new JComboBox<>(type);
        
        showFilterBtn = new JButton("show");

        showFilterBtn.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            CitizensType selectedType = comboBox.getItemAt(comboBox.getSelectedIndex());
            displayCitizens(selectedType);
        }
        });

        filterPanel = new JPanel(new GridLayout(1,2,10,10));
        filterPanel.add(comboBox);
        filterPanel.add(showFilterBtn);

        topPanel = new JPanel(new BorderLayout());
        topPanel.add(filterPanel,BorderLayout.CENTER);
    }

    public void displayCitizens(CitizensType filter) {
        // citizPanel.removeAll();

        // String[] headers = {"ID", "Age", "Health", "Type", "Status"};
        // for(String h : headers) citizPanel.add(new JLabel("<html><b>"+h+"</b></html>"));
        
        // for(CitizensDatabase c: CitizensDatabase.citizensList) {
        //     if(c.getType() == filter) {
        //         citizPanel.add(new JLabel(c.getID()));
        //         citizPanel.add(new JLabel(Integer.toString(c.getAge()) + "years"));
        //         citizPanel.add(new JLabel(c.getHealth().toString()));
        //         citizPanel.add(new JLabel(c.getType().toString()));

        //         JButton detailBtn = new JButton("Detail");
        //         citizPanel.add(detailBtn);
        //     }
        // }

        // citizPanel.revalidate();
        // citizPanel.repaint();
        citizPanel.removeAll();
        // ✅ แก้ไข: กำหนด rows เป็น 0 (ยืดหยุ่น) และ cols เป็น 5 (คงที่)
        citizPanel.setLayout(new GridLayout(0, 5, 5, 5)); 

        for(CitizensDatabase c : CitizensDatabase.citizensList) {
            if(c.getType() == filter) {
                citizPanel.add(new JLabel(c.getID()));
                citizPanel.add(new JLabel(c.getAge() + " ปี"));
                citizPanel.add(new JLabel(c.getHealth().toString()));
                citizPanel.add(new JLabel(c.getType().toString()));
                // แสดงสถานะที่พัก (Assignment)
                citizPanel.add(new JLabel(c.assignedShelter == null ? "รอจัดสรร" : c.assignedShelter));
            }
        }
        citizPanel.revalidate();
        citizPanel.repaint();
            
    }
}
