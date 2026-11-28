import java.util.*;


public class Quicksort {

    static int partition(int[] a , int l, int r){

        int pivot = a[r];
        int i = l-1;
        for(int j = l ; j < r; j++){
            if(a[j] <= pivot){
                i++;

                if(i != j){
                    int temp = a[i];
                    a[i] = a[j];
                    a[j] = temp;
                }
            }
        }
        if(i+1 != r){
            int t = a[i+1];
            a[i+1] = a[r];
            a[r] = t;
        }



        return i+1;    

    }

    static void quick(int[] a , int l , int r){
        if(l >= r){
            return;
        }
        int pivotin = partition(a,l,r);
        quick(a,pivotin+1,r);
        quick(a,l,pivotin-1);
    }


    public static void main(String[] args) {
        
        int[] arr = {24,9,29,14,30,27};
        quick(arr,0,5);

        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i]+" ");
        }

        

    
    }
    
}
