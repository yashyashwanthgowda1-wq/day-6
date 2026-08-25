package day6;

public class dup {
    public static void main(String[] args) {
        int[] array1 = {10, 20, 30, 20};
        int[] array2 = {30, 40, 50, 10};

        int[] merged = new int[array1.length + array2.length];

        for (int i = 0; i < array1.length; i++) {
            merged[i] = array1[i];
        }

        for (int i = 0; i < array2.length; i++) {
            merged[array1.length + i] = array2[i];
        }

        System.out.println("Without duplicates:");

        for (int i = 0; i < merged.length; i++) {
            boolean duplicate = false;

            for (int j = 0; j < i; j++) {
                if (merged[i] == merged[j]) {
                    duplicate = true;
                    break;
                }
            }

            if (!duplicate) {
                System.out.print(merged[i] + " ");
            }
        }
    }
}