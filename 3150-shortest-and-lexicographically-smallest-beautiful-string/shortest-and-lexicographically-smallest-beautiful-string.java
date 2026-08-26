class Solution {
    public String shortestBeautifulSubstring(String s, int k) {
        int n = s.length();

        int left = 0;
        int ones = 0;

        int minLen = Integer.MAX_VALUE;
        String ans = "";

        for (int right = 0; right < n; right++) {

            if (s.charAt(right) == '1') {
                ones++;
            }

            // Too many 1s: move left until exactly k remain.
            while (ones > k) {
                if (s.charAt(left) == '1') {
                    ones--;
                }
                left++;
            }

            // Exactly k ones: remove unnecessary leading zeros.
            while (left <= right && s.charAt(left) == '0') {
                left++;
            }

            if (ones == k) {
                int len = right - left + 1;
                String cur = s.substring(left, right + 1);

                if (len < minLen) {
                    minLen = len;
                    ans = cur;
                } else if (len == minLen && cur.compareTo(ans) < 0) {
                    ans = cur;
                }
            }
        }

        return ans;
    }
}