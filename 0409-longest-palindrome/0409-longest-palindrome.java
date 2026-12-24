import java.util.*;

class Solution {
    public int longestPalindrome(String s) {

        HashMap<Character, Integer> map = new HashMap<>();

        for(int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        int count = 0;
        boolean odd = false;

        for(char ch : map.keySet()) {

            if(map.get(ch) % 2 == 0) {
                count += map.get(ch);
            }
            else {
                count += map.get(ch) - 1;
                odd = true;
            }
        }

        if(odd) {
            count++;
        }

        return count;
    }
}