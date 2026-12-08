class Solution {
    public int removeElement(int[] nums, int val) {
        int n = nums.length;
        ArrayList<Integer> ls = new ArrayList<>();

        for(int i = 0; i < n; i++){
            if(nums[i] != val){
                ls.add(nums[i]);
            }
        }
        for(int i = 0; i < ls.size(); i++){
            nums[i] = ls.get(i);
        }
        return ls.size();
    }
}