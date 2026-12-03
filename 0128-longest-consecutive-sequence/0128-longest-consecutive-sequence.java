class Solution {
    public int longestConsecutive(int[] nums) {
        // int n = nums.length;
        // Arrays.sort(nums);
        // int count = 1;
        // int maxi = 0;
        // for(int i = 1; i < n; i++){
        //     if(nums[i] - nums[i-1] == 1){
        //         count++;
        //     }
        //     else if(nums[i] == nums[i-1]){
        //         continue;
        //     }
        //     else{
        //         count = 1;
        //     }
        //     maxi = Math.max(maxi ,count);
        // }
        // return maxi;

        HashSet<Integer> set = new HashSet<>();
        for(int num : nums){
            set.add(num);
        }
        int maxi = 0;
        for(int num : set){
            if(!set.contains(num - 1)){
                int count = 1;
                int x = num;

                while(set.contains(x+1)){
                    count++;
                    x++;
                }
                maxi = Math.max(maxi , count);
            }
        }
        return maxi;
    }
}