class Solution {
    public boolean isPalindrome(String s) {
        String fixed = "";
        
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isLetter(c) || Character.isDigit(c)) {
                fixed += c;
            }
        }

        fixed = fixed.toLowerCase();
        
        int left = 0;
        int right = fixed.length() - 1;

        while (left < right) {
            if (fixed.charAt(left) != fixed.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
