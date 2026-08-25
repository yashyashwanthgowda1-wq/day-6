package day6;

public class inter {

    public static void main(String[] args) {

        Integer[] array1 = {10,20,30};
        Integer[] array2 = {20,30,10,40};

        System.out.println("Intersection of two arrays:");

        for (int i = 0; i < array1.length; i++) {

            for (int j = 0; j < array2.length; j++) {

                if (array1[i].equals(array2[j])) {
                    System.out.println(array1[i]);
                }
            }
        }
    }
}