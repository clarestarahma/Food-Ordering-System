package GUINew;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Component;
import java.awt.Panel;

import GUINew.HalamanPesan.PanelBagianCetakPesanan;

import GUINew.HalamanPesan.HalamanPesanan;
import GUINew.HalamanPesan.PanelBagianCetakPesanan;
import GUINew.Home.HomePage;
import Program.InputPembelian;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class AllPages extends JFrame{
    CardLayout cardLayout = new CardLayout();
    JPanel all = new JPanel(cardLayout);
    JPanel home;
    JPanel orders;
    public AllPages(){
        setTitle("SISTEM PEMESANAN MAKANAN");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 800);
        setLayout(new BorderLayout());
        home = new HomePage(cardLayout, all);
        orders = new HalamanPesanan(cardLayout, all);
        all.add(home, "home");
        all.add(orders, "orders");
        add(all, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                JFrame frame = new AllPages();
                frame.setLocationRelativeTo(null);
                frame.setVisible(true);
            }
        });
    }
}
