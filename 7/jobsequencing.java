import java.util.*;


class jobsequencing {
    public static void main(String[] args) {
        String[] id = {"J1", "J2", "J3", "J4", "J5"};
        int[] d = {2, 1, 2, 1, 3};
        int md = 0;

for (int i = 0; i < d.length; i++) {
    if (d[i] > md) {
        md = d[i];
    }
}


        int[] p = {100, 19, 27, 25, 15};
        int n = id.length;

        for(int i = 0; i < n-1; i++){
            for(int j = i+1; j < n ; j++){
                if(p[i] < p[j]){
                    int temp = d[i];
                    d[i] = d[j];
                    d[j] = temp;

                    temp = p[i];
                    p[i] = p[j];
                    p[j] = temp;

                    String t = id[i];
                    id[i] = id[j];
                    id[j] = t;

                }
            }
        }

        String res[] = new String[md];

        int slots[] = new int[md];
        int profit = 0;

        for(int i = 0; i < n; i++){
            for(int j = d[i]; j >= 1; j--){
                if(slots[j-1] == 0){
                    slots[j-1] = 1;
                    res[j-1] = id[i];
                    profit = profit + p[i];
                    break;
                }
            }
        }
      
        for(int i = 0; i < md; i++){
             System.out.print(res[i]+" ");
        }
        System.out.println();

      
       
        System.out.println(profit);
    }
    
}
