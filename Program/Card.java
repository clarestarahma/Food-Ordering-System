package Program;

import javax.swing.JOptionPane;

public class Card implements Pembayaran {
    @Override
    public void pembayaranBerhasil(String amount){
        JOptionPane.showMessageDialog(null, "Pembayaran sebesar " + amount + " berhasil dengan metode pembayaran Kartu!");
    }
}
