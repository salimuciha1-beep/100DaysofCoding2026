public class Day91 {
    static boolean isgenap(int x){
        return x % 2 == 0;
    }
    public static void main(String[] args) {
        System.out.println(" 8 genap " + isgenap(8));
        System.out.println(" 3 genap " + isgenap(3));
    }
}
