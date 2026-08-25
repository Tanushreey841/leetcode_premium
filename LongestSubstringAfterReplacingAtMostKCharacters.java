public class LongestSubstringAfterReplacingAtMostKCharacters {

     public static void AfterReplacingAtMostKCharacters(String str,int k)
     {
          char arr[]=str.toCharArray();
          int charA[]=new int[26]; 
          int maxf=0;
          char maxi=' ';
          int left=0;
          int windowSize=0;
          int maxl=0;
          int maxwindow=0;
          for(int right=0;right<arr.length;right++)
          {
               charA[arr[right]-'a']++;
               System.out.println(charA[arr[right]-'a']);
               if (charA[arr[right] - 'a'] > maxf) {
                    maxf = charA[arr[right] - 'a'];
                    maxi = arr[right];
               }
                    // String str="aababba";
                    while((right-left+1)-maxf>k )
                    {
                         charA[arr[left] - 'a']--;
                          left++;
                    }
                    
                    windowSize=right-left+1;

                    if( windowSize>maxwindow)
                    {
                         maxwindow=windowSize;
                    }


                }


               
               System.out.println("max window is "+ maxwindow);
          System.out.println("maxf is "+maxf+"and char is "+maxi);
     }    
     public static void main(String[] args) {
          String str="aababa";
          int k=1;
          AfterReplacingAtMostKCharacters(str,k);
     }
}
