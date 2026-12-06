class Solution {
    public boolean hasDuplicate(int[] nums) {
        int n=nums.length;
        HashMap<Integer,Integer>mapp=new HashMap<>();
        for(int i=0;i<n;i++){
            if(mapp.containsKey(nums[i])){
                return true;
            }
            mapp.put(nums[i],i);
        }
        return false;
    }
}

