package com.daniel;


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class MyFrame extends JFrame implements ActionListener {

    JButton button = new JButton();
    JLabel label;

    MyFrame() {

        ImageIcon psOne = new ImageIcon("src/main/resources/icons/psone.png");
        Image scaledImage = psOne.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
        psOne = new ImageIcon(scaledImage);

        label = new JLabel();
        label.setIcon(psOne);
        label.setBounds(290, 350, 200, 200);
        label.setVisible(false);

        button.setBounds(200, 100, 400, 150);
        button.addActionListener(this);
        button.setText("Press the button");
        button.setFont(new Font("Arial", Font.PLAIN, 40));
        button.setForeground(Color.WHITE);
        button.setFocusable(false);
        button.setBorder(BorderFactory.createEtchedBorder());
        button.setBackground(Color.BLACK);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);
        setSize(800, 800);
        setLocationRelativeTo(null);
        setResizable(false);
        setVisible(true);
        add(button);
        add(label);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (actionEvent.getSource() == button) {
            System.out.println("button pressed");
            // we can also desable a button once, adding this action to the method:
            //button.setEnabled(false);
            label.setVisible(true);
        }
    }
}

public class JButtonTest {

    // JButton = a button that performs an action when clicked on

    public static void main(String[] args) {

        new MyFrame();
    }
}
