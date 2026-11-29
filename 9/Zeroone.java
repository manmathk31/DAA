import java.util.*;


public class Zeroone {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number of items: ");
        int n = sc.nextInt();

        int[] w = new int[n];
        int[] p = new int[n];

        System.out.println("Enter weight and profit of each item: ");

        for(int i = 0; i < n; i++){
            System.out.println("Item"+(i+1)+": ");
            w[i] = sc.nextInt();
            p[i] = sc.nextInt();

        }

        System.out.println("Enter knapsack capacity: ");

        int capacity = sc.nextInt();

        int dp[][] = new int[n+1][capacity+1];

        for(int i = 1; i <= n ; i++){
            for(int v = 1; v <= capacity; v++){
                if(w[i-1] <= v){
                    int take = p[i-1]+dp[i-1][v - w[i-1]];

                    int nottake = dp[i-1][v];
                    dp[i][v] = Math.max(take,nottake);

                }else{
                    dp[i][v] = dp[i-1][v];
                }

            }
        }

        System.out.println("\nDP table");

        System.out.println("Item/w ");

        for(int v = 0 ; v <= capacity; v++){
            System.out.println(v + " ");
        }
        System.out.println();

        for(int i = 0; i <= n ; i++){
            System.out.println(i+ " ");

            for(int v = 0; v<= capacity; v++){
                System.out.println(dp[i][v]+" ");

            }
            System.out.println();

        }

        int v = capacity;
        int totalweight = 0;
        int totalprofit = 0;
        System.out.println("\n selected Items: ");

        for(int i = n ; i> 0; i--){
            if(dp[i][v] != dp[i-1][v]){
                System.out.println("Item " + i +
                        " Weight: " + w[i-1] +
                        " Profit: " + p[i-1]);
                totalweight += w[i-1];
                totalprofit += p[i-1];

                v = v - w[i-1];
                
            }
        }

        System.out.println("\nMaximum Profit: " + dp[n][capacity]);
        System.out.println("Total Weight: " + totalweight);
        System.out.println("Total Profit: " + totalprofit);




    }
    
}
