
import java.util.Arrays;

class Solution {
    public int minimumPushes(String word) {
        int[] arr = new int[26];

        // Step 1: Count frequency of each character
        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            arr[ch - 'a']++;
        }

        // Step 2: Sort frequencies in ascending order
        Arrays.sort(arr);

        int s = 0;

        // Step 3: Calculate minimum pushes
        for (int i = 0; i < 26; i++) {
            s += arr[25 - i] * (i / 8 + 1);
        }

        return s;
    }
}
