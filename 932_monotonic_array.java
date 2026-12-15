class Solution {
    public boolean isMonotonic(int[] nums) {
        int asc =1;
        int des =1;
        for(int i=0;i<nums.length-1;i++){
                if(nums[i] <= nums[i+1]){
                    asc++;
                }
                if(nums[i] >= nums[i+1]){
                    des++;
                }           
            }
           
        if(asc == nums.length || des == nums.length)return true;
        return false;
        }

    }