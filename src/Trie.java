// Trie: a trie data structure class to store a dictionary

public class Trie<T> {
    private TrieNode<T> root;

    // ----------------------------
    // Constructor
    // ----------------------------
    public Trie() {
        root = new TrieNode<>('\0', null);
    }

    public TrieNode<T> getRoot() {
        return root;
    }

    // ----------------------------
    // Trie methods
    // ----------------------------

    // insert(word, value): insert word in trie with value
    public void insert(String word, T value) {
        TrieNode<T> current = root;

        for (int i = 0; i < word.length(); i++) {
            current = current.addChild(word.charAt(i));
        }

        current.setWord(true);
        current.setValue(value);
    }

    // search(key): find node for given key
    public TrieNode<T> search(String key) {
        TrieNode<T> current = root;

        for (int i = 0; i < key.length(); i++) {
            current = current.getChild(key.charAt(i));
            if (current == null) {
                return null;
            }
        }

        return current;
    }

    // contains(word): return true if word exists in trie, false
    // otherwise
    public boolean contains(String word) {
        TrieNode<T> node = search(word);
        return node != null && node.isWord();
    }

    // remove(word): remove word from trie, return true if word
    // existed, false otherwise
    public boolean remove(String word) {
        TrieNode<T> node = search(word);
        if (node == null || !node.isWord()) {
            return false;
        }

        node.setWord(false);
        node.setValue(null);

        while (node != root && !node.isWord() && !node.hasChildren()) {
            TrieNode<T> parent = node.getParent();
            parent.removeChild(node.getKey());
            node = parent;
        }

        return true;
    }
}
