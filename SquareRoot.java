public class SquareRoot {
     public int root(int k)
     {
          int start=0;
          int end=k/2;
          int ans=0;
          int mid=-1;
          while(start<=end)
          {
                mid=start+(end-start)/2;
               
               if((mid*mid)==k)
               {
                    return mid;
               }
               else if(mid*mid>k)
               {
                    end=mid-1;
               }
               else
               {
                    ans=mid;
                    start=mid+1;

               }
          
          }
          return ans;

     }
     public static void main(String[]args)
     {
          int k=26;
          SquareRoot s=new SquareRoot();
         
          System.out.println( s.root(k));

     }
     
}
