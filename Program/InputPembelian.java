 package Program;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.StringJoiner;

public class InputPembelian {
    private static ArrayList<Menu> listPesanan = new ArrayList<>();
    public static void simpanPesanan(Menu menu){
        listPesanan.add(menu);
    }
    public static void inputData(String nama){
        Pelanggan pelanggan = new Pelanggan(nama, listPesanan);
        StringJoiner stringJoinerInputToFile = new StringJoiner(",", "{", "}");
        StringJoiner stringJoinerPesanan = new StringJoiner(",", "[", "]");
        try (FileWriter fw = new FileWriter("src/File/Daftar_Pembelian.txt", true);
        BufferedWriter bw = new BufferedWriter(fw)) {
            stringJoinerInputToFile.add(pelanggan.getNama());
            for(Menu menu : pelanggan.getListPesanan()){
                stringJoinerPesanan = new StringJoiner(",", "[", "]");
                    if(menu instanceof Ramen){
                        Ramen ramen = (Ramen) menu;
                        stringJoinerPesanan.add(ramen.getNamaRamen());
                        stringJoinerPesanan.add(ramen.getJenisKaldu());
                        stringJoinerPesanan.add(Integer.toString(ramen.getJumlah()));
                        stringJoinerPesanan.add(Double.toString(ramen.getHarga()));
                        stringJoinerInputToFile.add(stringJoinerPesanan.toString());
                    } else if(menu instanceof Minuman){
                        Minuman minuman = (Minuman) menu;
                        stringJoinerPesanan.add(minuman.getNamaMinuman());
                        stringJoinerPesanan.add(minuman.getJenis());
                        stringJoinerPesanan.add(Integer.toString(minuman.getJumlah()));
                        stringJoinerPesanan.add(Double.toString(minuman.getHarga()));
                        stringJoinerInputToFile.add(stringJoinerPesanan.toString());
                    }
                }
                bw.write(stringJoinerInputToFile.toString());
                bw.newLine();
        } catch (Exception e) {
            System.out.println("Error!");
        }
    }
    public static void removeListPesanan() {
        listPesanan.clear();
    }
}