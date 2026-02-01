package Program;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.StringTokenizer;

import javax.swing.JOptionPane;


public class RamenMenuReader {
    public static ArrayList<Menu> readFileMenu(String pathFile){
        ArrayList<Menu> listMenu = new ArrayList<>();
        String menu = "";
        StringTokenizer menuToken;

        try (FileReader fileReader = new FileReader(pathFile);
            BufferedReader bufferedReader = new BufferedReader(fileReader)) {

            while((menu = bufferedReader.readLine()) != null){
                menuToken = new StringTokenizer(menu, ",[]");
                        String nama = menuToken.nextToken().trim();
                        String path = menuToken.nextToken();
                        double harga = Double.parseDouble(menuToken.nextToken().trim());
                        int jumlah = 0;
                        String jenis = "";
                        
                        listMenu.add(new Ramen(nama, path, harga, jumlah, jenis));
                    
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal Membaca File!");
            System.exit(1);
        }
        return listMenu;
    }
}
