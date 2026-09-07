public class FloodFill {
     public static void Fill(int arr[][])
     {
          for(int i=0;i<arr.length;i++)
          {
               for(int j=0;j<arr[0].length;j++)
               {
                    int up=arr[i-1][j];
                    int left=arr[i][j-1];
                    int down=arr[i+2][j];
                    int right=arr[i][j+1];
               
               }
          }
     }
     public static void main(String[] args) {
          int arr[][]={{1,1,1},{1,1,0},{1,0,1}};
          Fill(arr);
     }
}
