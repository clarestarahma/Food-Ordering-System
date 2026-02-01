package Program;

public class Ramen extends Menu {
    private String namaRamen;
    private String jenisKaldu;
    public Ramen(String namaRamen, String pathFile, double harga, int jumlah, String jenisKaldu){
        super("Ramen", pathFile, harga, jumlah);
        this.namaRamen = namaRamen;
        this.jenisKaldu = jenisKaldu;
    }
    public void setNamaRamen(String namaRamen) {
        this.namaRamen = namaRamen;
    }
    public void setJenisKaldu(String jenisKaldu) {
        this.jenisKaldu = jenisKaldu;
    }
    
    public String getNamaRamen() {
        return namaRamen;
    }
    public String getJenisKaldu() {
        return jenisKaldu;
    }
    public void displayInfo(){
        System.out.printf("Nama Ramen : %s\nJenis Kaldu : %s\n", super.getJenisMenu().concat(" " + this.namaRamen), this.jenisKaldu);
    }
}