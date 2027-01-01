// basic and common program to understanding coomon codes

// class looping{
//     public static void main(String[] args) {

//         for (int i = 1; i <= 10; i++) {
//             System.out.println(i);
//         }

//     }
// }


// under standing the program logics for *

// class looping {
//     public static void main(String[] args) {

//         for (int i = 1; i <= 4; i++) {

//             for (int j = 1; j <= 4; j++) {
//                 System.out.print("* ");
//             }

//             System.out.println();
//         }
//     }
// }

// class Pattern2 {
//     public static void main(String[] args) {

//         for (int i = 1; i <= 5; i++) {

//             for (int j = 1; j <= i; j++) {
//                 System.out.print("* ");
//             }

//             System.out.println();
//         }
//     }
// }
class looping {

    public static int maxProfit(int[] prices) {

        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for (int i = 0; i < prices.length; i++) {

            // Find minimum price
            if (prices[i] < minPrice) {
                minPrice = prices[i];
            }

            // Calculate profit
            int profit = prices[i] - minPrice;

            // Update maximum profit
            if (profit > maxProfit) {
                maxProfit = profit;
            }
        }

        return maxProfit;
    }

    // Main method
    public static void main(String[] args) {

        int[] prices = {7, 1, 5, 3, 6, 4};

        int result = maxProfit(prices);

        System.out.println("Maximum Profit: " + result);
    }
}