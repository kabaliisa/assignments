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
	// TODO: implement insert(word, value)
    }

    // search(key): find node for given key
    public TrieNode<T> search(String key) {
	// TODO: implement search(key)
    }

    // contains(word): return true if word exists in trie, false
    // otherwise
    public boolean contains(String word) {
	// TODO: implement contains(word)
    }

    // remove(word): remove word from trie, return true if word
    // existed, false otherwise
    public boolean remove(String word) {
	// TODO: implement remove(word)
    }
}
