class Solution {
    private final int MAX_LEN = 10000;
    public List<List<String>> groupAnagrams(String[] strs) {
        final Map<String, List<String>> groups = new HashMap<>();

        for (final String str : strs) {
            final int[] freqMap = new int[26];
            for (final char c : str.toCharArray()) {
                freqMap[c - 'a']++;
            }
            final String groupKey = Arrays.toString(freqMap);
            final List<String> group = groups.getOrDefault(groupKey, new ArrayList<>(MAX_LEN));
            group.add(str);
            groups.put(groupKey, group);
        }

        return new ArrayList<>(groups.values());
    }
}
