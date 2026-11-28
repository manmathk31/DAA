import java.util.*;

public class Iterativebinarysearch {

    static int binarysearch(int arr[],int key){
        int low = 0;
        int high = arr.length-1;
        

        while(low <= high){
            int mid = low + (high - low)/2;
            if(arr[mid] == key){
                return mid;
            }
            if(arr[mid] > key){
                high = mid - 1;
            }else{
                low = mid+1;
            }
        }
        return -1;

       
    }
     public static void main(String[] args){
        int arr[] = {1, 2 ,3 , 45, 78 ,90};
        int ans = binarysearch(arr,45);
        System.out.println("index of your key is : "+ ans);


    }
    
}
