class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int m = nums2.length;

        ArrayList<Integer> l1 = new ArrayList<>();
        for(int i = 0; i < n; i++){
            l1.add(nums1[i]);
        }
        ArrayList<Integer> l2 = new ArrayList<>();
        for(int i = 0; i < m; i++){
            if(l1.contains(nums2[i]) & !l2.contains(nums2[i])){
                l2.add(nums2[i]);
            }
        }
        int[] ans = new int[l2.size()];

        for(int i = 0; i < l2.size(); i++) {
            ans[i] = l2.get(i);
        }

        return ans;
    }
}