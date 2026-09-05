public class Rowwithmaximumones {
     public static void maximumones(int arr[][]) 
     {
          int maxcount=Integer.MIN_VALUE;
          int row=0;
          for(int i=0;i<arr.length;i++)
          {
               int count=0;
               for(int j=0;j<arr[i].length;j++)
               {
                    System.out.println("arr[i][j] is "+arr[i][j]);
                    if(arr[i][j]==1)
                    {
                         count++;
                         System.out.println("count is "+ count);
                    }
               }
               if(maxcount<count)
               {
                    maxcount=count;
                    row=i;
               }
          }
          System.out.println(maxcount+"at row "+ row);
     }

     public static void main(String[] args) {

          int arr[][] = {
                    { 1, 0, 1, 1 },
                    { 0, 1, 1, 0 },
                    { 1, 1, 1, 1 },
                    { 0, 0, 1, 0 }
          };
          maximumones(arr);
     }
}
