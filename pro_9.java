public class pro_9 {
    public static void main(String[] args) {
        int a[] = {10, 20, 30, 20, 40};
        int found = 0;

        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] == a[j]) {
                    found = 1;
                    break;
                }
            }
            if (found == 1) {
                break;
            }
        }

        if (found == 1) {
            System.out.println("Duplicates Found");
        } else {
            System.out.println("No Duplicates");
        }
    }
}