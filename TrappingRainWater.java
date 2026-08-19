import java.util.Arrays;

public class TrappingRainWater {
     // algorithm is 
     // calculate the left max till end of array
     // calculate the rigth max till start of array
     // (min of rightmax and leftmax)-height


     public static void  TrappingRain(int arr[])
     {
          int left=0;
          int right=0;
          int height=0;
          // int maxHeight=0;
          int leftmax[]=new int [arr.length];
          int rightmax[]=new int [arr.length];
          for(int i=0;i<arr.length;i++)
          {
             left=Math.max(left,arr[i]);
             leftmax[i]=left;  
          }
          for(int i=arr.length-1;i>=0;i--)
               {
                  right=Math.max(right,arr[i]);
                  rightmax[i]=right;  
               }
               for(int i=0;i<arr.length;i++)
               {
                    height=height+((Math.min(leftmax[i],rightmax[i]))-arr[i]);
                    // maxHeight=Math.max(height,ma);
                    
               }
               System.out.println(Arrays.toString(arr));
               System.out.println(Arrays.toString(leftmax));
               System.out.println(Arrays.toString(rightmax));
               System.out.println("Height is "+height);

     }

     public static void main(String[] args) {
          int arr[]={5,2 ,1 ,2 ,4};
          TrappingRain(arr);
     }
}
