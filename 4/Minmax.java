import java.util.*;

public class Minmax {

    static int[] findminmax(int a[], int l, int r){

        int result[] = new int[2];
        int comp = 0;

        if(l == r){
            //no comaprisions
            result[0] = a[l];
            result[1] = a[r];
            return result;
        }

        //two members

        if(r == l+1){
            comp++;

            if(a[l]>a[r]){
                result[0] = a[r];
                result[1] = a[l];
                return result;

            }else{
                result[0] = a[l];
                result[1] = a[r];
                return result;
            }
        }

        int m = l +(r-l)/2;
        int[] left = findminmax(a, l, m);
        int[] right = findminmax(a, m+1, r);

        comp += 2;
        result[0] = Math.min(left[0],right[0]);
        result[1] = Math.max(left[1],right[1]);
        return result;


    }

    public static void main(String[] args) {
        int[] arr = {3, 6, 7, 80, 10};
        int res[]= findminmax(arr,0,arr.length-1);
        System.out.println("the min and max numbers are: ");
        for(int i = 0 ; i < res.length; i++){
            System.out.print(res[i]+" ");

        }

    }
    
}
