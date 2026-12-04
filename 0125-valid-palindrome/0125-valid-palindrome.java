class Solution {
    public boolean isPalindrome(String s) {
        s = s.replaceAll("[^a-zA-Z0-9]","").toLowerCase();
        int n = s.length();
        String copy = "";

        for(int i = n-1; i >= 0; i--){
            copy += s.charAt(i);
        }
        if(s.equals(copy)){
            return true;
        }
        return false;
    }
}