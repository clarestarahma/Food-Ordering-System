package GUINew.HalamanPesan;

import java.util.ArrayList;

import javax.swing.JLabel;
import javax.swing.JPanel;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;

import Program.InputPembelian;
import Program.Minuman;
import Program.Ramen;

public class PanelBagianCetakPesanan extends JPanel{
    private String nama = "";
    private double totalHargaKeseluruhan = 0;
    private static boolean sudahInputRamen = false;
    private static boolean sudahInputMinuman = false;
    public PanelBagianCetakPesanan(ArrayList<JPanel> panels){
        setLayout(new GridBagLayout());
        GridBagConstraints gbcPesanan = new GridBagConstraints();
        gbcPesanan.gridx = 0;
        gbcPesanan.gridy = 1;
        gbcPesanan.fill = GridBagConstraints.HORIZONTAL;
        gbcPesanan.anchor = GridBagConstraints.WEST;
        String hargaTotalStr;
        for (JPanel panel : panels) {
            if (panel instanceof DescriptionMenuRamen) {
                DescriptionMenuRamen ramen = (DescriptionMenuRamen) panel;
                int jumlah = Integer.parseInt(ramen.getLabelJumlah().getText());
                if (jumlah > 0) {
                    nama = ramen.judulMenu.getText().substring(12);
                    String varian = "";
                    if (ramen.pilihShoyu.isSelected()) varian = "Shoyu";
                    else if (ramen.pilihMala.isSelected()) varian = "Mala";
                    else if (ramen.pilihMiso.isSelected()) varian = "Miso";
                    else if (ramen.pilihCollagen.isSelected()) varian = "Collagen";

                    String hargaStr = ramen.labelHarga.getText().replaceAll("[^0-9.]", "");
                    double hargaSatuan = 0;
                    try {
                        hargaSatuan = Double.parseDouble(hargaStr);
                    } catch (NumberFormatException ex) {
                        hargaSatuan = 0;
                    }

                    double hargaTotalItem = hargaSatuan * jumlah;
                    totalHargaKeseluruhan += hargaTotalItem;

                    // Format harga total item dengan pemisah ribuan tanpa desimal
                    hargaTotalStr = String.format("%,.0f", hargaTotalItem);

                    JLabel labelItem = new JLabel(nama + " (" + varian + ") x" + jumlah + " - Rp " + hargaTotalStr);
                    gbcPesanan.gridy++;
                    if(!sudahInputRamen){
                        InputPembelian.simpanPesanan(new Ramen(nama, null, hargaSatuan, jumlah, varian));
                    }
                    add(labelItem, gbcPesanan);
                }
            } else if (panel instanceof DescriptionMenuMinuman) {
                DescriptionMenuMinuman minuman = (DescriptionMenuMinuman) panel;
                int jumlah = Integer.parseInt(minuman.labelJumlah.getText());
                if (jumlah > 0) {
                    nama = minuman.judulMenu.getText().substring(12);
                    String varian = "";
                    if (minuman.pilihHot.isSelected()) varian = "Hot";
                    else if (minuman.pilihIce.isSelected()) varian = "Ice";

                    String hargaStr = minuman.labelHarga.getText().replaceAll("[^0-9.]", "");
                    double hargaSatuan = 0;
                    try {
                        hargaSatuan = Double.parseDouble(hargaStr);
                    } catch (NumberFormatException ex) {
                        hargaSatuan = 0;
                    }

                    double hargaTotalItem = hargaSatuan * jumlah;
                    totalHargaKeseluruhan += hargaTotalItem;
                    hargaTotalStr = String.format("%,.0f", hargaTotalItem);

                    
                    JLabel labelItem = new JLabel(nama + " (" + varian + ") x" + jumlah + " - Rp " + hargaTotalStr);
                    gbcPesanan.gridy++;
                    if(!sudahInputMinuman){
                        InputPembelian.simpanPesanan(new Minuman(nama, null, hargaSatuan, jumlah, varian));
                    }
                    add(labelItem, gbcPesanan);
                }
            }
        }
        sudahInputMinuman = true;
        sudahInputRamen = true;
    }

    public static void setSudahInputMinuman(boolean sudahInputMinuman) {
        PanelBagianCetakPesanan.sudahInputMinuman = sudahInputMinuman;
    }

    public static void setSudahInputRamen(boolean sudahInputRamen) {
        PanelBagianCetakPesanan.sudahInputRamen = sudahInputRamen;
    }

    public String getNama() {
        return nama;
    }
    public double getTotalHargaKeseluruhan() {
        return totalHargaKeseluruhan;
    }
}
