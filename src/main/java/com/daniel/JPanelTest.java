package com.daniel;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class JPanelTest {
    public static void main(String[] args) {

        // Define o tamanho personalizado relativo ao tamanho da tela
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int width = (int) (screenSize.width * 0.9);
        int height = (int) (screenSize.height * 0.9);

        ImageIcon originalIcon = new ImageIcon("src/main/resources/icons/psone.png");
        Image scaledImage = originalIcon.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
        ImageIcon psOne = new ImageIcon(scaledImage);

        JLabel lbl = new JLabel("this is a label");
        lbl.setIcon(psOne);
        lbl.setBounds(200, 200, 200, 200); // setBounds place the component at this coordinates relative to the container

        TitledBorder customWhiteBorder = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.WHITE),
                "White title border",
                TitledBorder.CENTER,
                TitledBorder.TOP,
                new Font("Hack", Font.BOLD, 20),
                Color.WHITE
        );

        JPanel darkGreyPanel = new JPanel();
        darkGreyPanel.setBackground(Color.darkGray);
        darkGreyPanel.setBorder(customWhiteBorder);
        darkGreyPanel.add(lbl);
        darkGreyPanel.setLayout(null);

        JPanel bluePanel = new JPanel();
        bluePanel.setBackground(Color.blue);

        JPanel greenPanel = new JPanel();
        greenPanel.setBackground(Color.green);
        greenPanel.setBounds(0, height / 2, width, height / 2);
        greenPanel.setBorder(BorderFactory.createLineBorder(Color.black, 5, false));

        JPanel yellowPanel = new JPanel();
        yellowPanel.setBackground(Color.yellow);

        JPanel topContainer = new JPanel();
        topContainer.setLayout(new GridLayout(1, 3));
        topContainer.add(darkGreyPanel);
        topContainer.add(bluePanel);
        topContainer.add(yellowPanel);
        topContainer.setBounds(0, 0, width, height / 2);

        JFrame frame = new JFrame();
        frame.setTitle("JPanel test");
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setLayout(null);
        //frame.setExtendedState(JFrame.MAXIMIZED_BOTH); // Avisa ao sistema operacional para maximizar a janela em ambas as direções (horizontal e vertical)
        frame.setSize(width, height);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new GridLayout(2, 1));

        frame.add(topContainer);
        frame.add(greenPanel);

        frame.setVisible(true);
    }
}
