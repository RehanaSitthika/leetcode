class Solution {
    public String customSortString(String order, String s) {

        StringBuilder ans = new StringBuilder();

        HashMap<Character, Integer> map = new HashMap<>();

        // Count frequency of each character
        for(char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        // Add characters according to order
        for(char ch : order.toCharArray()) {

            if(map.containsKey(ch)) {

                int count = map.get(ch);

                for(int i = 0; i < count; i++) {
                    ans.append(ch);
                }

                map.remove(ch);
            }
        }

        // Add remaining characters
        for(char ch : map.keySet()) {

            int count = map.get(ch);

            for(int i = 0; i < count; i++) {
                ans.append(ch);
            }
        }

        return ans.toString();
    }
}