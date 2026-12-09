class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> s1 = new HashSet<>();
        int n = nums.length;
        for(int i = 0; i < n; i++){
            if(!s1.contains(nums[i])){
                s1.add(nums[i]);
            }
        }
        return s1.size() != n;
    }
}