class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] add_up = new int[2];
        for (int i = 0; i<nums.length; i++){
            for (int j = 0; j<nums.length-1; j++){
                if (nums[i] + nums[j] == target){
                    add_up[0] = i;
                    add_up[1] = j;
                    break;
                }         
            }            
        }return add_up;  
    }
}