public class Day98 {
    static int fibonacci(int x){
        if (x <= 1) return 1;
        return fibonacci(x - 1) + fibonacci(x -2);    
    }
    public static void main(String[] args) {
        int n = 20;

        System.out.print("deretan fibonacci : ");
        for (int i = 0; i < n; i++) {
            System.out.print(fibonacci(i) + " ");
        }
        System.out.println();
    }
}
