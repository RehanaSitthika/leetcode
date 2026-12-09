
class Solution {
    public List<String> commonChars(String[] words) {

        List<String> list = new ArrayList<>();
        int minfreq[] = new int[26];

        for(int i = 0; i < words[0].length(); i++) {
            minfreq[words[0].charAt(i) - 'a']++;
        }

        for(int i = 1; i < words.length; i++) {

            int curr[] = new int[26];

            for(int j = 0; j < words[i].length(); j++) {
                curr[words[i].charAt(j) - 'a']++;
            }

            for(int j = 0; j < 26; j++) {
                minfreq[j] = Math.min(minfreq[j], curr[j]);
            }
        }

        for(int i = 0; i < 26; i++) {
            for(int j = 0; j < minfreq[i]; j++) {
                list.add(String.valueOf((char)('a' + i)));
            }
        }

        return list;
    }
}