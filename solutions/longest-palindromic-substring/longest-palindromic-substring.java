class Solution {
    public String longestPalindrome(String s) {
        if (s == null || s.length() < 1) {
            return "";
        }

        int start = 0;
        int end = 0;

        for (int i = 0; i < s.length(); i++) {
            // Odd-length palindrome centered at i
            int len1 = expandFromCenter(s, i, i);
            // Even-length palindrome centered between i and i + 1
            int len2 = expandFromCenter(s, i, i + 1);
            int maxLen = Math.max(len1, len2);

            if (maxLen > end - start + 1) {
                start = i - (maxLen - 1) / 2;
                end = i + maxLen / 2;
            }
        }

        return s.substring(start, end + 1);
    }

    private int expandFromCenter(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        // After the loop exits, left and right stepped one index past the valid palindrome
        return right - left - 1;
    }
}