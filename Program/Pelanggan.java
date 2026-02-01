package Program;
import java.util.ArrayList;
public class Pelanggan{
    private ArrayList<Menu> listPesanan = new ArrayList<>();
    private String nama;
    private double totalBayar = 0;
    private Pembayaran pembayaran;

    Pelanggan(String nama){
        this.nama = nama;
    }
    Pelanggan(String nama, ArrayList<Menu> listPesanan){
        this.nama = nama;
        this.listPesanan = listPesanan;
    }
    public ArrayList<Menu> getListPesanan() {
        return listPesanan;
    }
    public String getNama() {
        return nama;
    }
    public double getTotalBayar() {
        return totalBayar;
    }
    public Pembayaran getPembayaran() {
        return pembayaran;
    }
    public void tambahPesanan(Menu pesanan){
        this.listPesanan.add(pesanan);
        this.totalBayar += pesanan.getHarga() * pesanan.getJumlah();
    }
    public void removePesanan(Menu removePesanan){
        this.listPesanan.remove(removePesanan);
    }
    public void setPembayaran(Pembayaran pembayaran){
        this.pembayaran = pembayaran;
    }
    public void displayInfo(){
        System.out.println("=================================================");
        System.out.println("Nama : " + this.nama);
        for(Menu pesanan : listPesanan){
            if(pesanan instanceof Ramen){
                Ramen ramen = (Ramen) pesanan;
                System.out.printf("%-28s x%-5d Rp %-7.2f\n", ramen.getNamaRamen() + " | " + ramen.getJenisKaldu(), ramen.getJumlah(), (ramen.getHarga() * ramen.getJumlah()));
            }
            else if (pesanan instanceof Minuman){
                 Minuman minuman = (Minuman) pesanan;
                System.out.printf("%-15s %-12s x%-5d Rp %-7.2f\n", minuman.getNamaMinuman() + " (" + minuman.getJenis() + ") ", minuman.getJumlah(),(minuman.getHarga() * minuman.getJumlah()));
            }
            
        }

        System.out.println("Total : Rp " + this.totalBayar);
    }
}
