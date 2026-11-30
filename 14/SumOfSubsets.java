
import java.util.*;

public class SumOfSubsets {



    static void sumOfSubsets(
            int[] a, int index, int currentSum,
            int target, int remainingSum,

            ArrayList<Integer> subset) {

        if (currentSum == target) {

            System.out.println(subset);
            return;
        }

      
        if (index == a.length ||

            currentSum > target ||
            currentSum + remainingSum < target) {
            return;
        }

       
        subset.add(a[index]);

        sumOfSubsets(a, index + 1,
                currentSum + a[index],
                target, remainingSum - a[index], subset);

       
        subset.remove(subset.size() - 1);

     
        sumOfSubsets(a, index + 1,
                currentSum,
                target, remainingSum - a[index], subset);
    }

    public static void main(String[] args) {

        int[] a = {5, 10, 12, 13, 15, 18};
        int target = 30;

        Arrays.sort(a);

        int totalSum = 0;

        for (int x : a) {
            totalSum += x;
        }

        ArrayList<Integer> subset = new ArrayList<>();

        System.out.println("Subsets with sum " + target + ":");

        sumOfSubsets(a, 0, 0, target, totalSum, subset);
    }
}
