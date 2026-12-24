import java.util.*;

class Solution {
    public int longestKSubstr(String s, int k) {
        HashMap<Character, Integer> h = new HashMap<>();
        int ans = -1;
        int left = 0;

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);

            h.put(ch, h.getOrDefault(ch, 0) + 1);

            while (h.size() > k) {
                char c = s.charAt(left);
                h.put(c, h.get(c) - 1);

                if (h.get(c) == 0) {
                    h.remove(c);
                }

                left++;
            }

            if (h.size() == k) {
                ans = Math.max(ans, right - left + 1);
            }
        }

        return ans;
    }
}