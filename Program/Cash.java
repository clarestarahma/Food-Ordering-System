package Program;
// Implementasi Pembayaran Tunai

import javax.swing.JOptionPane;

public class Cash implements Pembayaran {
    @Override
    public void pembayaranBerhasil(String amount){
        JOptionPane.showMessageDialog(null, "Pembayaran sebesar " + amount + " berhasil dengan metode pembayaran Cash!");
    }
}
