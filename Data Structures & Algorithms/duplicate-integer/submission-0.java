class Solution {
    public boolean hasDuplicate(int[] nums) 
    {
        Map<Integer,Integer> prevMap = new HashMap<>();
        int n=nums.length;
        for(int i=0;i<n;i++)
        {
            if(prevMap.containsKey(nums[i]))
            {
                return true;
            }
            else
            {
                prevMap.put(nums[i],i);
            }
        }
        return false;
    }
}