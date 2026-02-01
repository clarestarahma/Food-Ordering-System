package GUINew.HalamanPesan;

import java.awt.*;
import javax.swing.JPanel;

public class HalamanPesanan extends JPanel{
    private JPanel panelResi;
    private boolean resiTampil = false;
    private CardLayout cardLayoutParent;
    private JPanel all;
    public HalamanPesanan(CardLayout cardLayoutParent, JPanel all){
        this.cardLayoutParent = cardLayoutParent;
        this.all = all;
        // setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(1200, 800));

        JPanel panelAll = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.gridy = 0;
        gbc.weighty = 1.0;

        panelResi = new JPanel();

        gbc.gridx = 0;
        gbc.weightx = 0.55;
        panelAll.add(new TampilanPesanan(this), gbc);
        
        panelResi = new JPanel(new BorderLayout());
        gbc.gridx = 1;
        gbc.weightx = 0.45;
        panelAll.add(panelResi, gbc);
        add(panelAll, BorderLayout.CENTER);
    }

    public void tampilkanResi(){
        if(!resiTampil){
            panelResi.add(new TampilanResi(cardLayoutParent, all), BorderLayout.CENTER);
            panelResi.revalidate();
            panelResi.repaint();
            resiTampil = true;
        }
    }

    public void hapusResi(){
        if(resiTampil){
            panelResi.removeAll();
            panelResi.revalidate();
            panelResi.repaint();
            resiTampil = false;
        }
    }
}
