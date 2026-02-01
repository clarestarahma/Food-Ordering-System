package GUINew.Home;

import javax.swing.*;
import java.awt.*;

public class HomePage extends JPanel {
    JPanel mainPanel; 
    JButton kasir;
    JLabel back;
    JLabel teks;
    JLabel teks2;

    public HomePage(CardLayout cardLayout, JPanel all){
       setLayout(new BorderLayout());

       ImageIcon icon3 = new ImageIcon(HomePage.class.getResource("/image/restoran.jpg"));
        
        Image scale3 = icon3.getImage().getScaledInstance(1600, 800, Image.SCALE_SMOOTH);
        ImageIcon image3 = new ImageIcon(scale3);

        back = new JLabel(image3);
        back.setLayout(new BorderLayout());
        // setContentPane(back);
        
        mainPanel = new JPanel();
        mainPanel.setLayout(new GridBagLayout());
        mainPanel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        teks = new JLabel("Oishii Yo!", SwingConstants.CENTER);
        teks.setFont(new Font("Helvetica", Font.BOLD, 80));
        teks.setForeground(Color.WHITE);
        mainPanel.add(teks, gbc);

        // gbc.insets = new Insets(20,20,10, 20);
        gbc.insets = new Insets(5,30, 100, 30);

        gbc.gridy = 1;
        teks2 = new JLabel("Ramen Restaurant", SwingConstants.CENTER);
        teks2.setFont(new Font("Helvetica", Font.BOLD, 25));
        teks2.setForeground(Color.WHITE);
        mainPanel.add(teks2, gbc);

        // gbc.insets = new Insets(10,30, 100, 30);
        gbc.gridy = 2;
        ImageIcon icon = new ImageIcon(HomePage.class.getResource("/image/2.png"));
      
        Image scale = icon.getImage().getScaledInstance(250, 60, Image.SCALE_AREA_AVERAGING);
        ImageIcon image1 = new ImageIcon(scale);

        kasir = new JButton(image1);
        kasir.setPreferredSize(new Dimension(250, 60));
        mainPanel.add(kasir, gbc);
        back.add(mainPanel, BorderLayout.CENTER);

        kasir.addActionListener(e -> {
            cardLayout.show(all, "orders"); // Pindah ke panel "orders"
        });

       add(back, BorderLayout.CENTER);  
    }
}