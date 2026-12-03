public class CienImpares {

    public static void main(String[] args) {

        int[] a = new int[50];

        for (int i = 0; i < a.length; i++) {
            a[i] = (i * 2) + 1;
        }

        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
    }
}