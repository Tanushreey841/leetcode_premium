public class RemoveDuplicateCharactersUsingTwoPointers {

     public static void  CharactersUsingTwoPointers(String str)
     {
          char arr[]=str.toCharArray();
          int j=0;
          int index=0;
          for(int i=0;i<arr.length;i++)
          {
              
               if(arr[i]!=arr[j])
               {
                   j++;                    
               }
               if(j>=arr.length)
                    {
                         break;
                    }
                    arr[j]=arr[i];
              
          }
          String ans=new String(arr,0,j+1);
          System.out.println(ans);
     }
     public static void main(String[] args) {
          String str="aabbcdeeffffggggh";
          CharactersUsingTwoPointers(str);
     }
}
