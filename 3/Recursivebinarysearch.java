import java.util.*;

public class Recursivebinarysearch {
    

    static int binaryseachrec(int arr[], int l, int h,int k){

        if(l > h){
            return -1;
        }

        int mid = l + (h-l)/2;
        if(arr[mid]== k){
            return mid;
        }

        if(arr[mid]> k){
            return binaryseachrec(arr,l,mid-1,k);
        }

        return binaryseachrec(arr,mid+1,h,k);  
        

    }

    public static void main(String[] args) {
        int arr[] = {1,2,3,5,7,8,9};
        System.out.println(binaryseachrec(arr,0,arr.length-1,2));
    }
}
