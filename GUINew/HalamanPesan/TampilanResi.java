package GUINew.HalamanPesan;

import Program.InputPembelian;
import Program.Card;
import Program.Cash;

import java.awt.*;
import java.awt.event.*;
import java.awt.CardLayout;
import java.util.ArrayList;
import javax.swing.*;

import GUINew.AllPages;

public class TampilanResi extends JPanel {
    private JPanel panelPanel;
    private CardLayout cardLayout;
    private CetakArrayStruk cetakStruk;
    private CetakInvoice cetakInvoice;
    private JPanel all;
    private CardLayout cardLayoutParent;
    public TampilanResi(CardLayout cardLayoutParent, JPanel all){
        this.all = all;
        this.cardLayoutParent = cardLayoutParent;
        setPreferredSize(new Dimension(150, 40));
        setLayout(new BorderLayout());
        cardLayout = new CardLayout();
        panelPanel = new JPanel(cardLayout);

        cetakStruk = new CetakArrayStruk(cardLayout, panelPanel, cardLayoutParent, all);
        cetakInvoice = new CetakInvoice(this);

        cetakStruk.setCetakInvoice(cetakInvoice);
        
        panelPanel.add(cetakStruk, "struk");
        panelPanel.add(cetakInvoice, "invoice");
        add(panelPanel, BorderLayout.NORTH);
    }
    public String getNama( ){
        return cetakStruk.getNama();
    }
    public String getMetodeBayar(){
        return cetakStruk.getMetodeBayar();
    }
    public JPanel getPanelParent(){
        return all;
    }
    public CardLayout getCardParent(){
        return cardLayoutParent;
    }
}

class CetakArrayStruk extends JPanel implements ActionListener{
    private JTextField txtNama;
    private ArrayList<JPanel> panels;
    private JRadioButton cash;
    private JRadioButton card;
    private CardLayout cardLayout;
    private JPanel panelCard;
    private ButtonGroup grup;
    private double totalHargaKeseluruhan = 0;
    private CetakInvoice cetakInvoice;
    private CardLayout cardLayoutParent;
    private JPanel all = new JPanel();
    public CetakArrayStruk(CardLayout cardLayout, JPanel panelCard, CardLayout cardLayoutParent, JPanel all){
        this.cardLayout = cardLayout;
        this.panelCard = panelCard;
        this.cardLayoutParent = cardLayoutParent;
        this.all = all;
        setLayout(new BorderLayout());
        JPanel panelStruk = new JPanel(new GridBagLayout());
        GridBagConstraints gbcStruk = new GridBagConstraints();
        gbcStruk.gridx = 0;
        gbcStruk.gridy = 0;
        gbcStruk.fill = GridBagConstraints.HORIZONTAL;
        gbcStruk.weightx = 1;
        gbcStruk.gridwidth = 2;
        gbcStruk.insets = new Insets(10,15,10,15);
        gbcStruk.anchor = GridBagConstraints.CENTER;
        JLabel labelStruk = new JLabel("Struk Pesanan", JLabel.CENTER);
        labelStruk.setFont(new Font(getName(), Font.BOLD, 20));
        panelStruk.add(labelStruk, gbcStruk);

        JLabel labelNama = new JLabel("Nama");
        labelNama.setFont(new Font(getName(), 1, 14));
        labelNama.setPreferredSize(new Dimension(50, 20));
        gbcStruk.gridwidth = 1;
        gbcStruk.gridy++;
        panelStruk.add(labelNama, gbcStruk);
        
        
        txtNama = new JTextField();
        gbcStruk.gridx++;
        panelStruk.add(txtNama, gbcStruk);
        
        int row = 3;
        gbcStruk.weightx = 1;
        gbcStruk.anchor = GridBagConstraints.CENTER;


        gbcStruk.gridx = 0;
        gbcStruk.gridwidth = 2;
        gbcStruk.insets = new Insets(5, 20, 5, 20);
        panels = GUINew.HalamanPesan.TampilanPesanan.getPanelMenu();
        JPanel panelPesanan = new PanelBagianCetakPesanan(panels);
        gbcStruk.gridy = row++;
        gbcStruk.anchor = GridBagConstraints.WEST;
        gbcStruk.fill = GridBagConstraints.NONE;
        panelStruk.add(panelPesanan, gbcStruk);

        // Nampilkan total harga keseluruhan
        gbcStruk.gridy = row++;
        gbcStruk.insets = new Insets(10, 15, 10, 15);

        PanelBagianCetakPesanan panelBagianPesanan = (PanelBagianCetakPesanan) panelPesanan;
        
        totalHargaKeseluruhan = panelBagianPesanan.getTotalHargaKeseluruhan();

        JLabel labelTotal = new JLabel("Total Harga: Rp " + String.format("%,.0f", totalHargaKeseluruhan));
        labelTotal.setFont(new Font(getName(), Font.BOLD, 16));
        panelStruk.add(labelTotal, gbcStruk);

        //metode pembayaran 
        JPanel panelPembayaran = new JPanel(new GridBagLayout());
        JLabel labelPembayaran = new JLabel("Metode Pembayaran");
        GridBagConstraints gbcBayar = new GridBagConstraints();
        gbcBayar.gridx = 0;
        gbcBayar.gridy = 0;
        gbcBayar.anchor = GridBagConstraints.WEST;
        gbcBayar.fill = GridBagConstraints.HORIZONTAL;
        gbcBayar.insets = new Insets(5, 0, 5, 0);
        gbcBayar.weightx = 1;
        panelPembayaran.add(labelPembayaran, gbcBayar);

        gbcBayar.gridy++;
        cash = new JRadioButton("Cash");
        panelPembayaran.add(cash, gbcBayar);

        gbcBayar.gridx++;
        card = new JRadioButton("Card");
        panelPembayaran.add(card, gbcBayar);

        grup = new ButtonGroup();
        grup.add(cash);
        grup.add(card);

        gbcStruk.gridy = row++;
        gbcStruk.fill = GridBagConstraints.HORIZONTAL;
        panelStruk.add(panelPembayaran, gbcStruk);


        // button konfirmasi dan cancel
        gbcStruk.gridwidth = 1;
        gbcStruk.gridy = row++;
        JButton konfirmasi = new JButton("Konfirmasi Pembayaran");
        panelStruk.add(konfirmasi, gbcStruk);

        gbcStruk.gridx = 1;
        JButton cancel = new JButton("Cancel");
        panelStruk.add(cancel, gbcStruk);

        konfirmasi.setActionCommand("konfirmasi");
        cancel.setActionCommand("cancel");
        konfirmasi.addActionListener(this);
        cancel.addActionListener(this);

        add(panelStruk, BorderLayout.CENTER);
    }

    public void setCetakInvoice(CetakInvoice cetakInvoice){
        this.cetakInvoice = cetakInvoice;
    }

    public String getNama(){
        return txtNama.getText();
    }

    public String getMetodeBayar(){
        if(card.isSelected()){
            return "Card";
        }else if(cash.isSelected()){
            return "Cash";
        }else{
            return "";
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(this);
        if(e.getActionCommand().equals("konfirmasi")){
            if(getNama().equals("")){
                JOptionPane.showMessageDialog(frame, "Silahkan masukkan nama terlebih dahulu!");
            }else if(getMetodeBayar().equals("")){
                JOptionPane.showMessageDialog(frame, "Silahkan pilih metode pembayaran terlebih dahulu!");
            }else{
                cardLayout.show(panelCard, "invoice");
                cetakInvoice.refreshData();
                InputPembelian.inputData(getNama());
                if(getMetodeBayar().equalsIgnoreCase("card")){
                    Card card = new Card();
                    card.pembayaranBerhasil(String.format("%,.0f", totalHargaKeseluruhan));
                }else if(getMetodeBayar().equalsIgnoreCase("cash")){
                    Cash cash = new Cash();
                    cash.pembayaranBerhasil(String.format("%,.0f", totalHargaKeseluruhan));
                }
            }
        }
        else if(e.getActionCommand().equals("cancel")){
            JOptionPane.showMessageDialog(frame, "Pembayaran Gagal!");
            PanelBagianCetakPesanan.setSudahInputMinuman(false);
            PanelBagianCetakPesanan.setSudahInputRamen(false);
            InputPembelian.removeListPesanan();
            TampilanPesanan.getPanelMenu().clear();
            frame.dispose();
            JFrame newFrame = new JFrame();
            newFrame = new AllPages();
            newFrame.setVisible(true);
            newFrame.setLocationRelativeTo(null);
        }
    }
}


class CetakInvoice extends JPanel{
    private TampilanResi parentPanel;
    private JLabel cetakNama;
    private JLabel labelPembayaran;
    private CardLayout cardLayoutParent;
    private JPanel all;
    public CetakInvoice(TampilanResi parentPanel){
        this.parentPanel = parentPanel;
        setCardLayoutParent(parentPanel.getCardParent(), parentPanel.getPanelParent());
        setLayout(new BorderLayout());
        JPanel panelStruk = new JPanel(new GridBagLayout());
        GridBagConstraints gbcStruk = new GridBagConstraints();
        gbcStruk.gridx = 0;
        gbcStruk.gridy = 0;
        gbcStruk.fill = GridBagConstraints.HORIZONTAL;
        gbcStruk.weightx = 1;
        gbcStruk.gridwidth = 2;
        gbcStruk.insets = new Insets(10,15,10,15);
        gbcStruk.anchor = GridBagConstraints.CENTER;
        JLabel labelStruk = new JLabel("INVOICE", JLabel.CENTER);
        labelStruk.setFont(new Font(getName(), Font.BOLD, 20));
        panelStruk.add(labelStruk, gbcStruk);

        cetakNama = new JLabel("Nama ");
        cetakNama.setFont(new Font(getName(), 1, 14));
        cetakNama.setPreferredSize(new Dimension(50, 20));
        gbcStruk.gridwidth = 1;
        gbcStruk.gridy++;
        panelStruk.add(cetakNama, gbcStruk);
        
        double totalHargaKeseluruhan = 0;
        int row = 3;
        gbcStruk.weightx = 1;
        gbcStruk.anchor = GridBagConstraints.CENTER;

        gbcStruk.gridx = 0;
        gbcStruk.gridwidth = 2;
        gbcStruk.insets = new Insets(5, 20, 5, 20);
        ArrayList<JPanel> panels = GUINew.HalamanPesan.TampilanPesanan.getPanelMenu();
        JPanel panelPesanan = new PanelBagianCetakPesanan(panels);
        gbcStruk.gridx = 0;
        gbcStruk.gridy = row++;
        gbcStruk.insets = new Insets(10, 15, 10, 15);
        gbcStruk.fill = GridBagConstraints.NONE;
        gbcStruk.anchor = GridBagConstraints.WEST;
        panelStruk.add(panelPesanan, gbcStruk);
        
        PanelBagianCetakPesanan panelBagianPesanan = (PanelBagianCetakPesanan) panelPesanan;

        totalHargaKeseluruhan = panelBagianPesanan.getTotalHargaKeseluruhan();
        
        gbcStruk.gridy = row++;
        JLabel labelTotal = new JLabel("Total Harga: Rp " + String.format("%,.0f", totalHargaKeseluruhan));
        labelTotal.setFont(new Font(getName(), Font.BOLD, 16));
        panelStruk.add(labelTotal, gbcStruk);

        labelPembayaran = new JLabel("Metode Pembayaran");
        gbcStruk.gridy = row++;
        panelStruk.add(labelPembayaran, gbcStruk);


        // button backToHome
        gbcStruk.gridwidth = 2;
        gbcStruk.fill = GridBagConstraints.HORIZONTAL;
        gbcStruk.gridy = row++;
        JButton backToHome = new JButton("Back To Home");
        panelStruk.add(backToHome, gbcStruk);

        backToHome.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(CetakInvoice.this);
                PanelBagianCetakPesanan.setSudahInputMinuman(false);
                PanelBagianCetakPesanan.setSudahInputRamen(false);
                InputPembelian.removeListPesanan();
                TampilanPesanan.getPanelMenu().clear();
                frame.dispose();
                JFrame newFrame = new JFrame();
                newFrame = new AllPages();
                newFrame.setVisible(true);
                newFrame.setLocationRelativeTo(null);
            }
        });

        add(panelStruk, BorderLayout.CENTER);
    }

    public void setCardLayoutParent(CardLayout cardLayoutParent, JPanel all) {
        this.cardLayoutParent = cardLayoutParent;
        this.all = all;
    }

    public void refreshData() {
        // update label nama pelanggan
        cetakNama.setText("Nama : " + parentPanel.getNama());
        labelPembayaran.setText("Metode Pembayaran : " + parentPanel.getMetodeBayar());    
        revalidate();
        repaint();
    }
}