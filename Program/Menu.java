package Program;
public abstract class Menu {
    private String jenisMenu;
    private String pathFile;
    private int jumlah;
    private double harga;

    Menu(String jenisMenu, String pathFile, double harga, int jumlah){
        this.jenisMenu = jenisMenu;
        this.pathFile = pathFile;
        this.harga = harga;
        this.jumlah = jumlah;
    }

    public void setJenisMenu(String jenisMenu) {
        this.jenisMenu = jenisMenu;
    }
    public String getJenisMenu() {
        return this.jenisMenu;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }
    public void setPathFile(String pathFile) {
        this.pathFile = pathFile;
    }
    public double getHarga() {
        return this.harga;
    }
    
    public String getPathFile() {
        return pathFile;
    }
    
    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }
    public int getJumlah() {
        return jumlah;
    }

    abstract void displayInfo();
}
