class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer , Integer> map = new HashMap<>();
        int n = nums.length;
        for(int i=0; i<nums.length; i++){
             int count = map.getOrDefault(nums[i], 0) + 1;

             if(count > n/2){
                return nums[i];
            }
            map.put(nums[i],count);
        }
        return -1;
    }
}