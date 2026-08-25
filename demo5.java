package day6;

public class demo5 {

    public static void main(String[] args) {
        int[] numbers = {5, 3, -22, 4, -10, 6, 2};

        int currentProfit = 0;
        int bestProfit = 0;

        for (int i = 0; i < numbers.length; i++) {
            currentProfit = currentProfit + numbers[i];

            if (currentProfit < 0) {
                currentProfit = 0;
            }

            if (currentProfit > bestProfit) {
                bestProfit = currentProfit;
            }
        }

        System.out.println("Maximum profit = " + bestProfit);
    }
}