import java.util.Scanner;

public class KalkulatorVolume {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilihan = -1;

        while (pilihan != 0) {
            System.out.println("\nMENU");
            System.out.println("0. KELUAR");
            System.out.println("1. HITUNG VOLUME BALOK");
            System.out.println("2. HITUNG VOLUME BOLA");
            System.out.println("3. HITUNG VOLUME KERUCUT");
            System.out.println("4. HITUNG VOLUME SILINDER");
            System.out.println("5. HITUNG VOLUME LIMAS SEGITIGA");
            System.out.print("MASUKKAN PILIHAN ANDA: ");
            pilihan = input.nextInt();

            if (pilihan == 1) {
                System.out.print("Masukkan panjang: ");
                double panjang = input.nextDouble();
                System.out.print("Masukkan lebar: ");
                double lebar = input.nextDouble();
                System.out.print("Masukkan tinggi: ");
                double tinggi = input.nextDouble();
                double volume = panjang * lebar * tinggi;
                System.out.println("Volume Balok = " + volume);
            } else if (pilihan == 2) {
                System.out.print("Masukkan jari-jari bola: ");
                double r = input.nextDouble();
                double volume = (4.0 / 3.0) * Math.PI * Math.pow(r, 3);
                System.out.println("Volume Bola = " + volume);
            } else if (pilihan == 3) {
                System.out.print("Masukkan jari-jari alas kerucut: ");
                double r = input.nextDouble();
                System.out.print("Masukkan tinggi kerucut: ");
                double t = input.nextDouble();
                double volume = (1.0 / 3.0) * Math.PI * Math.pow(r, 2) * t;
                System.out.println("Volume Kerucut = " + volume);
            } else if (pilihan == 4) {
                System.out.print("Masukkan jari-jari silinder: ");
                double r = input.nextDouble();
                System.out.print("Masukkan tinggi silinder: ");
                double t = input.nextDouble();
                double volume = Math.PI * Math.pow(r, 2) * t;
                System.out.println("Volume Silinder = " + volume);
            } else if (pilihan == 5) {
                System.out.print("Masukkan luas alas limas segitiga: ");
                double alas = input.nextDouble();
                System.out.print("Masukkan tinggi limas segitiga: ");
                double tinggi = input.nextDouble();
                double volume = (1.0 / 3.0) * alas * tinggi;
                System.out.println("Volume Limas Segitiga = " + volume);
            } else if (pilihan == 0) {
                System.out.println("Terima kasih telah menggunakan program ini.");
            } else {
                System.out.println("Pilihan tidak valid. Silakan coba lagi.");
            }
        }
