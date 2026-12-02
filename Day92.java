import java.util.Scanner;

public class Day92 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("masukkan angka desimal : ");
        double x = sc.nextDouble();

        System.out.println("ceil    : " + Math.ceil(x));
        System.out.println("floor   : " + Math.floor(x));
        System.out.println("round   : " + Math.round(x));
    }
}
