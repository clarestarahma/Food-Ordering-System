package Program;

public class Minuman extends Menu {
    private String namaMinuman;
    private String jenisPanasDingin;

   public Minuman(String namaMinuman, String pathFile,double harga, int jumlah, String jenisPanasDingin){
    super("Minuman", pathFile, harga, jumlah);
    this.namaMinuman = namaMinuman;
    this.jenisPanasDingin = jenisPanasDingin;
   }

   public String getNamaMinuman(){
    return this.namaMinuman;
   }
   public void setNamaMinuman(String namaMinuman){
    this.namaMinuman = namaMinuman;
   }

   public void setJenis (String jenisPanasDingin){
    this.jenisPanasDingin = jenisPanasDingin;
   }

   public String getJenis(){
    return this.jenisPanasDingin;
   }

   public void displayInfo(){
    System.out.printf("Minuman : %s\nHarga : %.2f\nUkuran : %s\nJenis : %s\n", super.getJenisMenu(), super.getHarga(), this.jenisPanasDingin);
   }
}
