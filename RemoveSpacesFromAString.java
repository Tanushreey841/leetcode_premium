public class RemoveSpacesFromAString {

     public static void SpacesFromAString(String str)
     {
          char arr[]=str.toCharArray();
          int j=0;
          for(int i=0;i<arr.length;i++)
          {
               char ch=arr[i];
               if(ch==' ')
               {
                    continue;
               }
               arr[j]=ch;
               j++;
          }
          String s=new String(arr,0,j);
          System.out.println(s);
     }

     public static void main(String[] args) {
          String str="ja v a";
          SpacesFromAString(str);
     }

}
