public class Day97 {
    static int faktorial(int x){
        if (x <= 1) return 1;
        return x * faktorial(x - 1);
    }
    public static void main(String[] args) {
        System.out.println("5! = " + faktorial(5));
        System.out.println("10! = " + faktorial(10));
        
    }
}
