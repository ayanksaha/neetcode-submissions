class Solution {
    private final int MAX_LEN = 10000;
    public List<List<String>> groupAnagrams(String[] strs) {
        final Map<String, List<String>> groups = new HashMap<>();

        String groupKey;
        for (final String str : strs) {
            groupKey = formFreqMap(str);
            final List<String> group = groups.getOrDefault(groupKey, new ArrayList<>(MAX_LEN));
            group.add(str);
            groups.put(groupKey, group);
        }

        // final List<List<String>> anagrams = new ArrayList<>(MAX_LEN);
        // for (final List<String> group : groups.values()) {
        //     anagrams.add(group);
        // }
        return new ArrayList<>(groups.values());
    }

    private String formFreqMap(final String str) {
        final int[] freqMap = new int[26];
        for (final char c : str.toCharArray()) {
            freqMap[c - 'a']++;
        }
        return Arrays.toString(freqMap);
    }
}
