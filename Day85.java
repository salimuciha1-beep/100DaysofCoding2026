import java.util.Scanner;

public class Day85 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("masukkan jumlah array");
        int x = sc.nextInt();

        int[] data = new int[x];

        for (int i = 0; i < data.length; i++) {
            System.out.println("data ke " + i + " :");
            data[i] = sc.nextInt();
        }
        int min = data[0];
        for (int i = 0; i < data.length; i++) {
            if (data[i] < min) {
                min = data[i];
            }
        }
          System.out.println("angka minimal : " + min);

    }
}

    
