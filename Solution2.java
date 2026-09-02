import java.util.ArrayList;
import java.util.Arrays;
import java.util.*;

public class Solution2 {
    public static void Sol(String str, int k) {
        
        char arr[]=str.toCharArray();
        HashSet<Character>set=new HashSet<>();
        HashMap<Character,Integer>map=new HashMap<>();
        // for(int i=0;i<arr.length;i++)
        // {
        //     map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        // }
        int length=0;
        int maxlen=Integer.MIN_VALUE;
        int count=0;
        int j=0;


        for(int i=0;i<arr.length;i++)
            {
                
                // ppppqqqqpqs
                map.put(arr[i],map.getOrDefault(arr[i],0)+1);
                while(map.size()>k)
                {
                    map.put(arr[i],map.get(arr[i])-1);
                    j++;
                    if(map.get(arr[i])<0)
                    {
                        map.remove(arr[i]);
                    }
                }   
                length=i-j+1;
                maxlen=Math.max(maxlen,length);

            }
            System.out.println("max len is "+maxlen);


        
    }

    public static void main(String[] args) {
        String s = "ppppqqqqpqs";
        int k = 2;
        Sol(s, k);

    }
}
