public class Day95 {
    static int tambah(int x, int y){
        return x + y;
    }
        static int kurang(int x, int y){
        return x - y;
    }
    static int kali(int x, int y){
        return x * y;
    }
    static double bagi(int x, int y){
        return (double) x / y;
    }
    public static void main(String[] args) {
       int x = 20;
       int y = 10;

       System.out.println(x + " + " + y +" = " + tambah(x, y));
       System.out.println(x + " - " + y +" = " + kurang(x, y));
       System.out.println(x + " * " + y +" = " + kali(x, y));
       System.out.println(x + " / " + y +" = " + bagi(x, y));
    }
}
