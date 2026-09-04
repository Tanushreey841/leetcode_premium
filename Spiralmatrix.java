
public class Spiralmatrix {
     public static void matrix(int arr[][]) {

          int colStart = 0;
          int colEnd = arr[0].length - 1;
          int rowBegin = 0;
          int rowEnd = arr.length - 1;
      
          while (colStart <= colEnd && rowBegin <= rowEnd) {
      
              // RIGHT
              for (int i = colStart; i <= colEnd; i++) {
                  System.out.print(arr[rowBegin][i] + " ");
              }
              rowBegin++;
      
              // DOWN
              for (int i = rowBegin; i <= rowEnd; i++) {
                  System.out.print(arr[i][colEnd] + " ");
              }
              colEnd--;
      
              // LEFT
              for (int i = colEnd; i >= colStart; i--) {
                  System.out.print(arr[rowEnd][i] + " ");
              }
              rowEnd--;
      
              // UP
              for (int i = rowEnd; i >= rowBegin; i--) {
                  System.out.print(arr[i][colStart] + " ");
              }
              colStart++;
          }
      }

     public static void main(String[] args) {
          int arr[][] = {
                    { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 }
          };

          matrix(arr);

     }
}
