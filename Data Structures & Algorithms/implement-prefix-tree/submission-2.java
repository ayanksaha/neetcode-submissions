class PrefixTree {
    private static class TrieNode {
        char c;
        TrieNode[] children;
        boolean isTerminal;

        public TrieNode(char c) {
            this.c = c;
            this.children = new TrieNode[26];
        }

        void setIsTerminal(boolean isTerminal) {
            this.isTerminal = isTerminal;
        }
    }

    private TrieNode head;

    public PrefixTree() {
        this.head = new TrieNode('\u0000');
    }

    public void insert(String word) {
        TrieNode p = head;
        for (char c : word.toCharArray()) {
            if (Objects.isNull(p.children[c - 'a'])) {
                p.children[c - 'a'] = new TrieNode(c);
            }
            p = p.children[c - 'a'];
        }
        p.setIsTerminal(true);
    }

    public boolean search(String word) {
        TrieNode p = head;
        for (char c : word.toCharArray()) {
            if (Objects.isNull(p.children[c - 'a'])) {
                return false;
            }
            p = p.children[c - 'a'];
        }
        return p.isTerminal;
    }

    public boolean startsWith(String prefix) {
        TrieNode p = head;
        for (char c : prefix.toCharArray()) {
            if (Objects.isNull(p.children[c - 'a'])) {
                return false;
            }
            p = p.children[c - 'a'];
        }
        return true;
    }
}
