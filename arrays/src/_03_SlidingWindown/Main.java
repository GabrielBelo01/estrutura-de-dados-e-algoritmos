package _03_SlidingWindown;

import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        System.out.println(maximumLengthSubstring("bbaaccabcd"));
    }

    public static int maximumLengthSubstring(String s) {

        int l = 0;
        int r = 0;

        int max = 1;

        Map<Character, Integer> counter = new HashMap<>();

        counter.put(s.charAt(0), 1);

        while (r < s.length() - 1) {

            r++;

            char current = s.charAt(r);

            counter.put(current, counter.getOrDefault(current, 0) + 1);

            while (counter.get(current) == 3) {

                char leftChar = s.charAt(l);
                counter.put(leftChar, counter.get(leftChar) - 1);

                l++;
            }

            max = Math.max(max, r - l + 1);
        }

        return max;
    }
}
