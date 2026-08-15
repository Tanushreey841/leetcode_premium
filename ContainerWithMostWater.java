//Water = Width × Minimum Height
public class ContainerWithMostWater {
     public static void MostWater(int arr[])
     {
          int i=0;
          int j=arr.length-1;
          int minHeight;
          int distance=0;
         int  maximumVolume=0;
         int area;
          while(i<j)
          {
               minHeight=Math.min(arr[i],arr[j]);
               distance=j-i;
               System.out.println("---------------------------------------");
               System.out.println("distance is "+distance);
               area=minHeight*distance;
               maximumVolume=Math.max(maximumVolume, area);
               System.out.println(i+"="+arr[i]);
               i++;
               System.out.println(j+"="+arr[j]);
               j--;
               System.out.println("area is "+area);
               
          }
          System.out.println("ContainerWithMostWater is "+maximumVolume);

     }
     public static void main(String[] args) {
          int arr[]={1 ,8 ,6 ,2 ,5 ,4 ,8 ,3 ,7};
     MostWater(arr);
     }
}
