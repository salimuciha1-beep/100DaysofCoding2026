import java.util.Scanner;

public class Day90 {
    static void perkenalan(String nama, int umur){
        System.out.println("perkenalkan nama saya " + nama + ", umur saya " + umur + " tahun.");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("masukkan nama :");
        String nama = sc.nextLine();
        System.out.print("masukkan umur :");
        int umur = sc.nextInt();

        perkenalan(nama, umur);
    }
}
