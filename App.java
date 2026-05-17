import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Masukkan Panjang:");
        double panjangSE = input.nextDouble();
        System.out.println("Masukkan Lebar:");
        double lebarSE = input.nextDouble();
        
        SegiEmpat se = new SegiEmpat(); 
        se.panjang = panjangSE;         
        se.lebar = lebarSE;             
        se.cetakLuas("Persegi panjang", se.luas()); 

        System.out.println("Masukkan Panjang:");
        double panjangS = input.nextDouble();
        System.out.println("Masukkan Tinggi:");
        double tinggiS = input.nextDouble();
        
        Segitiga segitiga = new Segitiga(); 
        segitiga.cetakLuas("Segitiga siku-siku", segitiga.luas(panjangS, tinggiS)); 
    }
}