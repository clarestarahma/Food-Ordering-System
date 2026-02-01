package GUINew.HalamanPesan;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import Program.RamenMenuReader;
import Program.Ramen;
import Program.Minuman;

import javax.swing.*;
import Program.Menu;
import Program.MinumanMenuReader;

public class TampilanPesanan extends JPanel {
    private static ArrayList<JPanel> panelMenu = new ArrayList<JPanel>();
    private JPanel panelContent;
    private JScrollPane scrollPane;
    private JButton checkOut;
    static Color color = new Color(255,214,235);
    private HalamanPesanan tampilResi;
    public TampilanPesanan(HalamanPesanan tampilResi){
        this.tampilResi = tampilResi;
        //layout luar
        setLayout(new BorderLayout());
        panelContent = new JPanel();
        panelContent.setBorder(BorderFactory.createEmptyBorder(0,5,0,5));
        panelContent.setLayout(new BoxLayout(panelContent, BoxLayout.Y_AXIS));
        scrollPane = new JScrollPane(panelContent, ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS, ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setPreferredSize(new Dimension(500, 400));
        add(scrollPane, BorderLayout.CENTER);
        //layout luar end

        //panel checkout
        JPanel panelCheckOut = new JPanel(new BorderLayout());
        checkOut = new JButton("Checkout");
        panelCheckOut.add(checkOut, BorderLayout.CENTER);
        checkOut.setPreferredSize(new Dimension(150, 50));
        add(checkOut, BorderLayout.PAGE_END);
        //end

        // judul
        JLabel labelJudul = new JLabel("OISHII YO! ORDERS");
        labelJudul.setBorder(BorderFactory.createEmptyBorder(0,0,10,0));
        labelJudul.setFont(new Font(getName(), Font.BOLD, 22));
        labelJudul.setAlignmentX(CENTER_ALIGNMENT);
        panelContent.add(labelJudul, BorderLayout.PAGE_START);
        //end judul
        
        ArrayList<Menu> daftarMenu = RamenMenuReader.readFileMenu("src/File/Ramen.txt");
        ArrayList<Menu> menu2 = MinumanMenuReader.readFileMinuman("src/File/Minuman.txt");
        for(Menu menu : menu2){
            daftarMenu.add(menu);
        }
        for(Menu menu : daftarMenu){
            if(menu instanceof Ramen){
                Ramen ramen = (Ramen) menu;
                panelContent.add(new DescriptionMenuRamen(ramen.getNamaRamen(), ramen.getPathFile(), ramen.getHarga()));
            }else if(menu instanceof Minuman){
                Minuman minuman = (Minuman) menu;
                panelContent.add(new DescriptionMenuMinuman(minuman.getNamaMinuman(), minuman.getPathFile(), minuman.getHarga()));
            }
        }
        
        
        checkOut.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                boolean isValid = false;
                for(JPanel panel : panelMenu){
                    int jumlah = 0;
                    if(panel instanceof DescriptionMenuRamen){
                        DescriptionMenuRamen ramen = (DescriptionMenuRamen) panel;
                        jumlah = Integer.parseInt(ramen.getLabelJumlah().getText());
                    }else if(panel instanceof DescriptionMenuMinuman){
                        DescriptionMenuMinuman minuman = (DescriptionMenuMinuman) panel;
                        jumlah = Integer.parseInt(minuman.labelJumlah.getText());
                    }
                    if(jumlah > 0){
                        isValid = true;
                        break;
                    }
                }
                if(isValid){
                    tampilResi.hapusResi();
                    tampilResi.tampilkanResi();
                } else {
                    tampilResi.hapusResi();
                    JOptionPane.showMessageDialog(null, "Anda belum memilih menu. Silahkan pilih terlebih dahulu!");
                }
            }
        }); 
    }
    
    public static ArrayList<JPanel> getPanelMenu(){
        return panelMenu;
    }
}

class DescriptionMenuRamen extends JPanel implements ActionListener{
    JLabel judulMenu, labelKuah, labelHarga, labelJumlah;
    JCheckBox pilihShoyu, pilihMala, pilihCollagen, pilihMiso;
    // ButtonGroup btnGrup;
    private JButton btnTambah, btnKurang;
    static Color color = new Color(255,214,235);
    DescriptionMenuRamen(String namaRamen, String pathImage, double harga){
        setLayout(new BorderLayout());

        //panel menu 1
        JPanel panel = new JPanel(new GridBagLayout()); //panel menu
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 0, 0, 5);
        ImageIcon img = null; 
        Image img2 = null;
        Image scaledImg = null;
        try {
            img = new ImageIcon(getClass().getResource(pathImage));
            img2 = img.getImage();
            scaledImg = img2.getScaledInstance(130, 130, Image.SCALE_SMOOTH);
            img = new ImageIcon(scaledImg);
        } catch (Exception e) {
            int result = JOptionPane.showConfirmDialog(null, "Gambar menu gagal diproses! Apakah anda ingin melanjutkan?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
            if(result == 1 || result == -1){
                System.exit(1);
            }
        }
        JLabel ikon = new JLabel(img);
        gbc.fill = GridBagConstraints.BOTH;
        gbc.gridx = 0;
        gbc.weightx = 0.1;
        gbc.anchor = GridBagConstraints.WEST;
        ikon.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(ikon, gbc); 

        judulMenu = new JLabel("Nama Menu : " + namaRamen);
        judulMenu.setBorder(BorderFactory.createEmptyBorder(0,5,5,5));
        labelKuah = new JLabel("Varian Kuah");
        labelKuah.setBorder(BorderFactory.createEmptyBorder(5,5,5,5));
        pilihShoyu = new JCheckBox("Shoyu");
        pilihShoyu.setBackground(color);
        pilihShoyu.setEnabled(false);
        pilihMala = new JCheckBox("Mala"); 
        pilihMala.setBackground(color);
        pilihMala.setEnabled(false);
        pilihCollagen = new JCheckBox("Collagen");
        pilihCollagen.setBackground(color);
        pilihCollagen.setEnabled(false);
        pilihMiso = new JCheckBox("Miso");
        pilihMiso.setBackground(color);
        pilihMiso.setEnabled(false);

        JPanel panelDesc = new JPanel();
        panelDesc.setBackground(color);
        panelDesc.setAlignmentX(LEFT_ALIGNMENT);
        panelDesc.setLayout(new GridBagLayout());
        panelDesc.setBorder(BorderFactory.createEmptyBorder(5, 5, 0, 0));
        GridBagConstraints gbcPanelDesc = new GridBagConstraints();
        gbcPanelDesc.fill = GridBagConstraints.BOTH;
        gbcPanelDesc.gridx = 0;
        gbcPanelDesc.weightx = 1.0;
        gbcPanelDesc.anchor = GridBagConstraints.WEST;
        panelDesc.add(judulMenu, gbcPanelDesc);
        gbcPanelDesc.gridy = 1;
        panelDesc.add(labelKuah, gbcPanelDesc);

        JPanel panelButtonHotIce = new JPanel(new GridLayout(1, 4, 5, 0));
        panelButtonHotIce.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelButtonHotIce.setMaximumSize(new Dimension(Integer.MAX_VALUE, 20));
        panelButtonHotIce.setBackground(color);
        panelButtonHotIce.add(pilihShoyu);
        panelButtonHotIce.add(pilihMala);
        panelButtonHotIce.add(pilihMiso);
        panelButtonHotIce.add(pilihCollagen);
        gbcPanelDesc.gridy = 2;
        panelDesc.add(panelButtonHotIce, gbcPanelDesc);

        labelHarga = new JLabel("Harga : Rp " + harga);

        gbcPanelDesc.gridy = 3;
        panelDesc.add(labelHarga, gbcPanelDesc);
        
        btnTambah = new JButton("+");
        btnTambah.setPreferredSize(new Dimension(41, 20));
        labelJumlah = new JLabel("0");
        btnKurang = new JButton("-");
        btnKurang.setPreferredSize(new Dimension(41, 20));
        JPanel panelTambahPesanan = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        panelTambahPesanan.setPreferredSize(new Dimension(Integer.MAX_VALUE, 35));
        panelTambahPesanan.setBackground(color);
        panelTambahPesanan.add(btnKurang);
        panelTambahPesanan.add(labelJumlah);
        panelTambahPesanan.add(btnTambah);
        gbcPanelDesc.gridy = 4;
        panelDesc.add(panelTambahPesanan, gbcPanelDesc);
        
        gbc.gridx = 1;
        gbc.weightx = 0.9;
        panel.add(panelDesc, gbc);

        add(panel, BorderLayout.CENTER);

        btnKurang.addActionListener(this);
        btnTambah.addActionListener(this);
        pilihCollagen.addActionListener(this);
        pilihMala.addActionListener(this);
        pilihMiso.addActionListener(this);
        pilihShoyu.addActionListener(this);

        TampilanPesanan.getPanelMenu().add(this);
    }
    public JLabel getLabelJumlah() {
        return labelJumlah;
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == btnKurang){
            if(Integer.parseInt(labelJumlah.getText()) > 0){
                labelJumlah.setText(Integer.toString(Integer.parseInt(labelJumlah.getText()) - 1));
                setEnablePilihanKuah();
            }
        } else if(e.getSource() == btnTambah){
            labelJumlah.setText(Integer.toString(Integer.parseInt(labelJumlah.getText()) + 1));
            setEnablePilihanKuah();
        } else if(e.getSource() == pilihCollagen){
            pilihMala.setSelected(false);
            pilihMiso.setSelected(false);
            pilihShoyu.setSelected(false);
        }else if(e.getSource() == pilihMala){
            pilihCollagen.setSelected(false);
            pilihMiso.setSelected(false);
            pilihShoyu.setSelected(false);
        }else if(e.getSource() == pilihMiso){
            pilihCollagen.setSelected(false);
            pilihMala.setSelected(false);
            pilihShoyu.setSelected(false);
        } else if(e.getSource() == pilihShoyu){
            pilihCollagen.setSelected(false);
            pilihMala.setSelected(false);
            pilihMiso.setSelected(false);
        }
    }

    private void setEnablePilihanKuah(){
        if(Integer.parseInt(labelJumlah.getText()) > 0){
            
            pilihCollagen.setEnabled(true);
            pilihMala.setEnabled(true);
            pilihMiso.setEnabled(true);
            pilihShoyu.setEnabled(true);
        }else{
            pilihCollagen.setSelected(false);
            pilihMala.setSelected(false);
            pilihMiso.setSelected(false);
            pilihShoyu.setSelected(false);
            pilihCollagen.setEnabled(false);
            pilihMala.setEnabled(false);
            pilihMiso.setEnabled(false);
            pilihShoyu.setEnabled(false);
        }
    }
}

class DescriptionMenuMinuman extends JPanel implements ActionListener{
    JLabel judulMenu, labelHotIce, labelHarga, labelJumlah;
    JCheckBox pilihIce, pilihHot;
    // ButtonGroup btnGrup;
    JButton btnTambah, btnKurang;
    static Color color = new Color(255,214,235);
    DescriptionMenuMinuman(String namaRamen, String pathImage, double harga){
        setLayout(new BorderLayout());

        //panel menu 1
        JPanel panel = new JPanel(new GridBagLayout()); //panel menu
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 0, 0, 5);
        // panel.setBackground(color);
        ImageIcon img = null;
        Image img2 = null;
        Image scaledImg = null;
        try {
            img = new ImageIcon(getClass().getResource(pathImage));
            img2 = img.getImage();
            scaledImg = img2.getScaledInstance(130, 130, Image.SCALE_SMOOTH);
            img = new ImageIcon(scaledImg);
            
        } catch (Exception e) {
            int result = JOptionPane.showConfirmDialog(null, "Gambar menu gagal diproses! Apakah anda ingin melanjutkan?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
            if(result == 1 || result == -1){
                System.exit(1);
            }
        }
        JLabel ikon = new JLabel(img);
        gbc.fill = GridBagConstraints.BOTH;
        gbc.gridx = 0;
        gbc.weightx = 0.1;
        gbc.anchor = GridBagConstraints.WEST;
        ikon.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(ikon, gbc); 

        judulMenu = new JLabel("Nama Menu : " + namaRamen);
        judulMenu.setBorder(BorderFactory.createEmptyBorder(0,5,5,5));
        labelHotIce = new JLabel("Hot / Ice");
        labelHotIce.setBorder(BorderFactory.createEmptyBorder(5,5,5,5));
        pilihIce = new JCheckBox("Ice");
        pilihIce.setBackground(color);
        pilihIce.setEnabled(false);
        pilihHot = new JCheckBox("Hot"); 
        pilihHot.setBackground(color);
        pilihHot.setEnabled(false);

        JPanel panelDesc = new JPanel();
        panelDesc.setBackground(color);
        panelDesc.setAlignmentX(LEFT_ALIGNMENT);
        panelDesc.setLayout(new GridBagLayout());
        panelDesc.setBorder(BorderFactory.createEmptyBorder(5, 5, 0, 0));
        GridBagConstraints gbcPanelDesc = new GridBagConstraints();
        gbcPanelDesc.fill = GridBagConstraints.BOTH;
        gbcPanelDesc.gridx = 0;
        gbcPanelDesc.weightx = 1.0;
        gbcPanelDesc.anchor = GridBagConstraints.WEST;
        panelDesc.add(judulMenu, gbcPanelDesc);
        gbcPanelDesc.gridy = 1;
        panelDesc.add(labelHotIce, gbcPanelDesc);

        JPanel panelButtonHotIce = new JPanel(new GridLayout(1, 4, 5, 0));
        panelButtonHotIce.setAlignmentX(Component.LEFT_ALIGNMENT);
        panelButtonHotIce.setMaximumSize(new Dimension(Integer.MAX_VALUE, 20));
        panelButtonHotIce.setBackground(color);
        panelButtonHotIce.add(pilihIce);
        panelButtonHotIce.add(pilihHot);
        gbcPanelDesc.gridy = 2;
        panelDesc.add(panelButtonHotIce, gbcPanelDesc);

        labelHarga = new JLabel("Harga : Rp " + harga);

        gbcPanelDesc.gridy = 3;
        panelDesc.add(labelHarga, gbcPanelDesc);
        
        
        btnTambah = new JButton("+");
        btnTambah.setPreferredSize(new Dimension(41, 20));
        labelJumlah = new JLabel("0");
        btnKurang = new JButton("-");
        btnKurang.setPreferredSize(new Dimension(41, 20));
        JPanel panelTambahPesanan = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        panelTambahPesanan.setPreferredSize(new Dimension(Integer.MAX_VALUE, 35));
        panelTambahPesanan.setBackground(color);
        panelTambahPesanan.add(btnKurang);
        panelTambahPesanan.add(labelJumlah);
        panelTambahPesanan.add(btnTambah);
        gbcPanelDesc.gridy = 4;
        panelDesc.add(panelTambahPesanan, gbcPanelDesc);
        
        gbc.gridx = 1;
        gbc.weightx = 0.9;
        panel.add(panelDesc, gbc);
        
        btnTambah.addActionListener(this);
        btnKurang.addActionListener(this);
        pilihHot.addActionListener(this);
        pilihIce.addActionListener(this);
        TampilanPesanan.getPanelMenu().add(this);
        add(panel, BorderLayout.CENTER);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == btnKurang){
            if(Integer.parseInt(labelJumlah.getText()) > 0){
                labelJumlah.setText(Integer.toString(Integer.parseInt(labelJumlah.getText()) - 1));
                setEnableHotIce();
            }
        } else if(e.getSource() == btnTambah){
            labelJumlah.setText(Integer.toString(Integer.parseInt(labelJumlah.getText()) + 1));
            setEnableHotIce();
        } else if(e.getSource() == pilihHot){
            pilihIce.setSelected(false);
        } else if(e.getSource() == pilihIce){
            pilihHot.setSelected(false);
        }
    }

    private void setEnableHotIce(){
        if(Integer.parseInt(labelJumlah.getText()) > 0){
            pilihHot.setEnabled(true);
            pilihIce.setEnabled(true);
        }else{
            pilihHot.setSelected(false);
            pilihIce.setSelected(false);
            pilihHot.setEnabled(false);
            pilihIce.setEnabled(false);
        }
    }
}

