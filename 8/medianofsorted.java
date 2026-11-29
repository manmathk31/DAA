import java.util.*;


public class medianofsorted {

    static void median(int[] a1, int[] a2, int n){

        int i = 0;
        int j = 0;
        int m1 = -1;
        int m2 = -1;
        for(int c =0; c <= n ; c++){
            if(i < n && j < n){
                m1 = m2;
                if(a1[i] <= a2[j]){
                    
                    m2 = a1[i];

                    i++;
                }else{
                    m2 = a2[j];
                    j++;

                }
            }else if(i < n){
                m1 = m2;
                m2 = a1[i];
                i++;
            }else{
                m1 = m2;
                m2 = a2[j];
                j++;
            }
        }
        System.out.println("the median of combined array is: ");

        System.out.println((m1+m2)/ 2.0);


    }

    public static void main(String[] args) {

        int[] a1 = {1,2,3,4,5};
        int[] a2 = {6,7,8,9,10};
        int n = a1.length;
        median(a1, a2, n);


       

        


    }
    
}
