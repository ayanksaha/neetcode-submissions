class Solution {
    private final int MAX_LEN = 10000;
    public List<List<String>> groupAnagrams(String[] strs) {
        final Map<Map<Character, Integer>, List<String>> groups = new HashMap<>();

        Map<Character, Integer> groupKey = new HashMap<>();
        for (final String str : strs) {
            groupKey = formFreqMap(str);
            List<String> group = groups.getOrDefault(groupKey, new ArrayList<>(MAX_LEN));
            group.add(str);
            groups.put(groupKey, group);
        }

        final List<List<String>> anagrams = new ArrayList<>(MAX_LEN);
        for (final List<String> group : groups.values()) {
            anagrams.add(group);
        }
        return anagrams;
    }

    private Map<Character, Integer> formFreqMap(final String str) {
        final Map<Character, Integer> freqMap = new HashMap<>();
        for (final char c : str.toCharArray()) {
            freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
        }
        return freqMap;
    }
}
