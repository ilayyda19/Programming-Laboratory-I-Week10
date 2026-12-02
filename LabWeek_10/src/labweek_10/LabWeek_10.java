
package labweek_10;

import javax.swing.*;

public class LabWeek_10 {

    public static void main(String[] args) {
      
        JFrame frame = new JFrame("Workshop Registration");
        frame.setSize(420, 560);
        JPanel panel = new JPanel();


        JLabel nameL = new JLabel("Participant name:");
        JTextField nameF = new JTextField(12);

        JLabel workshopL = new JLabel("Workshop:");
        String[] workshops = {"Robotics 150 TL", "Design 100 TL", "Coding 120 tl"};
        JComboBox<String> workshop = new JComboBox<>(workshops);
        workshop.setSelectedIndex(-1);   

        JLabel sessionL = new JLabel("Session:");
        JRadioButton morning = new JRadioButton("Morning");
        JRadioButton afternoon = new JRadioButton("Afternoon");
        ButtonGroup session = new ButtonGroup();   
        session.add(morning);
        session.add(afternoon);                    
        JCheckBox kit = new JCheckBox("Materials kit (+30 TL)");

        JLabel total = new JLabel("Total fee: 0 TL");

        JButton confirm = new JButton("Confirm");
        JButton clear = new JButton("Clear");

        JLabel warning = new JLabel(" ");

        JTextArea summary = new JTextArea(7, 30);
        summary.setEditable(false);
        JScrollPane scr = new JScrollPane(summary);

        
        java.awt.event.ActionListener ucretGuncelle = e -> {
            int fee = 0;
            String w = (String) workshop.getSelectedItem();  

            if (w == null) {
                total.setText("Total fee: 0 TL");  
                return;
            }
            if (w.equals("Robotics 150 TL")) {
                fee = 150;
            } else if (w.equals("Design 100 TL")) {
                fee = 100;
            } else if (w.equals("Coding 120 TL")) {
                fee = 120;
            }
            if (kit.isSelected()) {
                fee += 30;
            }
            total.setText("Total fee: " + fee + " TL");
        };
        workshop.addActionListener(ucretGuncelle);
        kit.addActionListener(ucretGuncelle);

        confirm.addActionListener(e -> {
            String name = nameF.getText().trim();   
            String w = (String) workshop.getSelectedItem();

           
            if (name.isEmpty()) {
                warning.setText("Enter your name.");
                return;
            }
            if (w == null) {
                warning.setText("Select a workshop.");
                return;
            }
            if (!morning.isSelected() && !afternoon.isSelected()) {
                warning.setText("Select a session.");
                return;
            }

          
            warning.setText(" ");  

            String sessionName = morning.isSelected() ? "Morning" : "Afternoon";
            String kitText = kit.isSelected() ? "Yes" : "No";

            summary.setText("Name: " + name + "\n"
                    + "Workshop: " + w + "\n"
                    + "Session: " + sessionName + "\n"
                    + "Materials kit: " + kitText + "\n"
                    + total.getText() + "\n"); 
        });

      
        clear.addActionListener(e -> {
            nameF.setText("");
            workshop.setSelectedIndex(-1);   
            session.clearSelection();       
            kit.setSelected(false);
            warning.setText(" ");
            summary.setText("");
            total.setText("Total fee: 0 TL");   
        });

        
        panel.add(nameL);
        panel.add(nameF);
        panel.add(workshopL);
        panel.add(workshop);
        panel.add(sessionL);
        panel.add(morning);
        panel.add(afternoon);
        panel.add(kit);
        panel.add(total);
        panel.add(confirm);
        panel.add(clear);
        panel.add(warning);
        panel.add(scr);

        frame.add(panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);   
    

    }
    
}
