/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tugasmodulmethod2;

import javax.swing.JOptionPane;
/**
 *
 * @author rizal
 */
public class Tugasmodulmethod2 {

    /**
     * @param args the command line arguments
     */
    
    static double luasPersegiPanjang(double panjang, double lebar){
        return panjang * lebar;
    }
    static double luasSegitiga(double alas, double tinggi){
        return 0.5 * alas * tinggi;
    }
    static double luasLingkaran(double r ){
        return Math.PI *r*r;
    }
    
    public static void main(String[] args) {
        // TODO code application logic here
        double p = Double.parseDouble(JOptionPane.showInputDialog("Masukkan panjang : "));
        double l = Double.parseDouble(JOptionPane.showInputDialog("masukkan lebar : "));
        double luasPP = luasPersegiPanjang(p, l);
        
        double a = Double.parseDouble(JOptionPane.showInputDialog("Masukkan alas : "));
        double t = Double.parseDouble(JOptionPane.showInputDialog("Masukkan tinggi : "));
        double luasS = luasSegitiga(a, t);
        
        double r = Double.parseDouble(JOptionPane.showInputDialog("Masukkan Jari-jari : "));
        double luasL = luasLingkaran(r);
        
        String hasil =
                "luas Persegi Panjang = "+luasPP +
                "\nluas Segitiga = "+luasS +
                "\nluas Lingkaran = "+String.format("%.2f", luasL);
        
        JOptionPane.showMessageDialog(null, hasil);
    }
    
}
