package com.daniel;

import javax.swing.*;

public class FirstStepsWithSwing {
    public static void main(String[] args) {

        // JFrame: GUI window to add components to

        JFrame frame = new JFrame(); // creates a frame
        frame.setTitle("JFrame titles goes here"); // sets title of the frame
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE); // exit out of application
        frame.setResizable(false); // prevent frame from being resized
        frame.setSize(820,820); // sets the x-dimension and y-dimension of the frame
        frame.setVisible(true); // make frame visible

        ImageIcon image = new ImageIcon(FirstStepsWithSwing.class.getResource("/icons/java.png")); // create an imageIcon

        frame.setIconImage(image.getImage()); // change icon of frame
    }
}
