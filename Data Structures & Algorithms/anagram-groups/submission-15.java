class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        final int n = strs.length;
        final Map<String, List<String>> groups = new HashMap<>(n);

        for (final String str : strs) {
            final int[] freqMap = new int[26];
            for (final char c : str.toCharArray()) {
                freqMap[c - 'a']++;
            }
            final String groupKey = Arrays.toString(freqMap);
            final List<String> group = groups.getOrDefault(groupKey, new ArrayList<>(n));
            group.add(str);
            groups.put(groupKey, group);
        }

        return new ArrayList<>(groups.values());
    }
}
