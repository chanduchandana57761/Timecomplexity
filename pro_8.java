public class pro_8 {
    public static void main(String[] args) {
        int a[] = {10, 20, 10, 30, 20, 10};
        int count = 0;

        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] == a[j]) {
                    count++;
                }
            }
        }

        System.out.println("Matching Pairs: " + count);
    }
}