package day6;

public class DEMO6 {
    public static void main(String[] args) {
        int[] profit = {100, 200, 150, 300, 250};
        int max = 0;
        for (int i = 0; i <= profit.length - 3; i++) {
            int sum = profit[i] + profit[i + 1] + profit[i + 2];
            if (sum > max) {
                max = sum;
            }
        }
        System.out.println("Maximum profit = " + max);
    }
}