package Program;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.StringTokenizer;

public class MinumanMenuReader{
    public static ArrayList<Menu> readFileMinuman(String pathFile){

        ArrayList<Menu> listMinuman = new ArrayList<>();
        String minuman = "";
        StringTokenizer minumanToken;

        try(FileReader fileReader = new FileReader(pathFile)) {
            BufferedReader bufferedReader = new BufferedReader(fileReader);

            while((minuman = bufferedReader.readLine()) != null){
                minumanToken = new StringTokenizer(minuman, ",[]");
                        String nama = minumanToken.nextToken().trim();
                        String path = minumanToken.nextToken();
                        double harga = Double.parseDouble(minumanToken.nextToken().trim());
                        int jumlah = 0;
                        String jenis = "";
                        
                        listMinuman.add(new Minuman(nama, path, harga, jumlah, jenis));
            }
        } catch (Exception e){
            System.out.println("Gagal membaca file!");
            System.exit(1);
        } 
        
        return listMinuman;
    }
}