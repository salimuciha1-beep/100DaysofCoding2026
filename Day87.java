public class Day87 {
    public static void main(String[] args) {
        int[] array = {3, 6, 8, 9};

        System.out.print("array awal               : ");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
        for (int i = 0; i < array.length; i++) {
            array[i] = array[i] * 2;
        }
        System.out.print("dikali dua               : ");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();

        int temp = array[0];
        array[0] =  array[array.length - 1];
        array[array.length - 1] = temp;

        System.out.print("tukar nilai awal-akhir   : ");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }
}
