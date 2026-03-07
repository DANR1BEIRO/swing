package com.daniel;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

public class JLabelTest {
    public static void main(String[] args) {

        ImageIcon originalImage = new ImageIcon("src/main/resources/icons/psone.png");
        Image scaledImage = originalImage.getImage().getScaledInstance(500, 500, Image.SCALE_SMOOTH);
        ImageIcon finalIcon = new ImageIcon(scaledImage);

        Border border = BorderFactory.createLineBorder(Color.RED, 5);

        JLabel label = new JLabel();
        label.setText("Label text here");

        label.setFont(new Font("Hack", Font.PLAIN, 30)); // set font of text
        label.setIcon(finalIcon);
        label.setHorizontalTextPosition(JLabel.CENTER); // set text LEFT, CENTER or RIGHT of icon
        label.setVerticalTextPosition(JLabel.TOP); // set text TOP, CENTER or BOTTOM of icon
        label.setForeground(Color.green); // set font color of text
        label.setIconTextGap(10); // set gap of text to image
        label.setBackground(Color.BLACK); // set background color of label
        label.setOpaque(true); // display background color
        label.setBorder(border);
        label.setVerticalTextPosition(JLabel.CENTER); // set vertical position of icon+text within label
        label.setHorizontalTextPosition(JLabel.CENTER);
        //label.setBounds(100, 100, 500, 500); // set x, y position within frame as well as dimensions

        JFrame frame = new JFrame();
        frame.setTitle("Label test");
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        //frame.setSize(1000, 1000);
        //frame.setLayout(null);
        frame.setVisible(true);
        frame.add(label);
        frame.pack();
    }
}
