class Solution {
    public boolean isPalindrome(String s) {
        String a = s.toLowerCase().trim();
        String c = s.toLowerCase().replaceAll("[^a-z0-9]", "");

        int left = 0;
        int right = c.length() - 1;

        while(left < right){
            if(c.charAt(left) != c.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}