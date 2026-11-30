import java.util.*;


public class rabincarp {

    static void search(String text, String pattern){
        int n = text.length();
        int m = pattern.length();

        if(m== 0||m > n){
            return;
        }

        int patternhash = 0;
        int texthash = 0;

        for(int i = 0; i < m; i++){
            patternhash += pattern.charAt(i);
            texthash += text.charAt(i);

        }

        for(int i = 0; i <= n-m; i++){
            if(patternhash == texthash){
                int j;
                for(j = 0; j < m;j++){
                    if(text.charAt(i+j) != pattern.charAt(j)){
                        break;
                    }
                }

                if(j == m){
                    System.out.println("pattern found at " + i);
                }
            }

            if(i < n-m){
                texthash = texthash - text.charAt(i) + text.charAt(i+m);
            }

        }

    }
    public static void main(String[] args) {
       String text = "ABABCA";
       String pattern = "ABC";
       search(text,pattern);


    }
}
