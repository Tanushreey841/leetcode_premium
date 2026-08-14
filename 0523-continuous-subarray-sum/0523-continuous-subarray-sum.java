class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        HashMap<Integer,Integer>map=new HashMap<>();
        int sum=0;
        int length;
        map.put(0,-1);
        for(int i=0;i<nums.length;i++)
        {
            sum=sum+nums[i];
            int remainder = sum % k;
            if(!map.containsKey(remainder))
            {
                map.put(remainder,i);
            }
            length=i-map.get(remainder);
            if(length>=2)
            {
                return true;
            }
        }
        return false;
        
    }
}