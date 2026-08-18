class Solution {
    public int mySqrt(int k) 
    {
        
          int start=1;
          int end=k/2;
          int ans=0;
          int mid=-1;
          if (k < 2) {
    return k;
}
          while(start<=end)
            {
                mid=start+(end-start)/2;
               
               if((long)(mid*mid)==k)
               {
                    return mid;
               }
               else if((long)mid*mid>k)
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
}
    
