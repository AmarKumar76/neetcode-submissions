class Solution {
    public boolean hasDuplicate(int[] nums) {
        int n = nums.length;
       ArrayList<Integer>list = new ArrayList<>();
       for(int i=0;i<n;i++){
        if(list.contains(nums[i])){
            return true;
        }
        list.add(nums[i]);
       }
       return false;
    }
}