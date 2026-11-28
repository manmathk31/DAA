import java.util.*;

public class Mergesort {

    static void merge(int[] a , int l, int r, int m){
        int i = l;
        int j = m+1;
        int k = 0;
        int temp[] = new int[r-l+1];

        while(i <= m && j <= r){
            if(a[i] <= a[j]){
                temp[k] = a[i];
                i++;
            }else{
                temp[k] = a[j];
                j++;
            }
            k++;
        }

        while(i <= m){
            temp[k] = a[i];
            i++;
            k++; 
        }
        while(j <= r){
            temp[k] = a[j];
            j++;
            k++; 
        }

        for(i = l, k = 0; i <=r ; i++, k++){
            a[i] = temp[k];

        }


    }

    static void mergesort(int[] a , int l , int r){
        if(l >= r){
            return;
        }
        int m = l + (r-l)/2;
        mergesort(a, l, m);
        mergesort(a,m+1, r);
        merge(a,l,r,m);

    }
    public static void main(String[] args) {
        int[] arr = {3,5,7,8,87,34};
        mergesort(arr,0,arr.length-1);
        System.out.println("this is your sorted array using mergesort: ");

        for(int i = 0 ; i < arr.length; i ++){
            System.out.print(arr[i]+" ");
        }
    }
    
}
