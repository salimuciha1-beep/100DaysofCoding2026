import java.util.Scanner;

public class Day86 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("masukkan array ");
        int x = sc.nextInt();
        int[] data = new int[x];

        for (int i = 0; i < data.length; i++) {
            System.out.println("data ke " + i + ":");
            data[i] = sc.nextInt();
        }
        System.out.println("masukkan angka yang di cari");
        int cari = sc.nextInt();

        int posisi = -1;
        for (int i = 0; i < data.length; i++) {
            if (data[i] == cari) {
                posisi = i;
                break;
            }
        }
        if (posisi != -1) {
            System.out.println("angka " + cari + " ditemukan di index " + posisi);
        }else{
            System.out.println("angka " + cari + " tidak ditemukan ");

        }

     }
}
