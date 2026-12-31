package Hash;

import java.util.HashSet;

public class LongestUniqueSubSString {

    int longestunique(String s) {

        HashSet<Character> set = new HashSet<>();

        int i = 0, j = 0;
        int maxLen = 0;

        while (j < s.length()) {

            char ch = s.charAt(j);

            if (!set.contains(ch)) {

                set.add(ch);
                j++;

            } else {

                while (set.contains(ch)) {
                    set.remove(s.charAt(i));
                    i++;
                }
            }

            int len = j - i;
            maxLen = Math.max(maxLen, len);
        }

        return maxLen;
    }

    public static void main(String[] args) {

        LongestUniqueSubSString obj = new LongestUniqueSubSString();

        String s = "abcabcbb";

        System.out.println("Longest unique substring length: "
                + obj.longestunique(s));
    }
}