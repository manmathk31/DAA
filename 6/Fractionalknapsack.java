import java.util.*;

public class Fractionalknapsack {


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double ans = 0;
        
        System.out.println("enter the capacity of knapsack: ");
        int cap = sc.nextInt();
        System.out.println("enter the numeber of items: ");
        int n = sc.nextInt();
        int[] w = new int[n];
        int[] v = new int[n];
        double[] r = new double[n];

        System.out.println("now add your weight and value separetaed by space: ");
        for(int i = 0; i < n ; i++){
            w[i] = sc.nextInt();
            v[i] = sc.nextInt();
            r[i] = (double)v[i]/w[i];

        }

        for(int i = 0; i < n-1; i++){
            for(int j = i+1; j< n ; j++){
                if(r[i] < r[j]){
                    double t = r[i];
                    r[i] = r[j];
                    r[j] = t;

                    int c = w[i];
                    w[i] = w[j];
                    w[j] = c;

                    c = v[i];
                    v[i] = v[j];
                    v[j] = c;



                }
            }
        }


        for(int i = 0; i< n ; i++){
            if(cap >= w[i]){
                cap = cap - w[i];
                ans = ans + v[i];

            }else{
                ans = ans+cap*r[i];
                break;
            }
        }

        System.out.println("maxiimum value is :  " + ans);


    }
    
}
