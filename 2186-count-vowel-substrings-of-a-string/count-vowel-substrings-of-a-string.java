class Solution {
    public int countVowelSubstrings(String word) {
        int c = 0;

        for (int i = 0; i < word.length(); i++) {
            HashMap<Character, Integer> map = new HashMap<>();

            for (int j = i; j < word.length(); j++) {

                if (word.charAt(j)=='a' || word.charAt(j)=='e' ||
                    word.charAt(j)=='i' || word.charAt(j)=='o' ||
                    word.charAt(j)=='u') {

                    map.put(word.charAt(j),
                        map.getOrDefault(word.charAt(j), 0) + 1);

                    if (map.size() == 5) {
                        c++;
                    }

                } else {
                    break;
                }
            }
        }

        return c;
    }
}