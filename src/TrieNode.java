import java.util.HashMap;
import java.util.Map;

public class TrieNode<T> {
    private char key;
    private T value;
    private boolean isWord;
    private Map<Character, TrieNode<T>> children;
    private TrieNode<T> parent;

    public TrieNode(char key, TrieNode<T> parent) {
        this.key = key;
        this.parent = parent;
        this.value = null;
        this.isWord = false;
        this.children = new HashMap<>();
    }

    public char getKey() {
        return key;
    }

    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
    }

    public boolean isWord() {
        return isWord;
    }

    public void setWord(boolean isWord) {
        this.isWord = isWord;
    }

    public TrieNode<T> getParent() {
        return parent;
    }

    public Map<Character, TrieNode<T>> getChildren() {
        return children;
    }

    public TrieNode<T> getChild(char c) {
        return children.get(c);
    }

    public TrieNode<T> addChild(char c) {
        TrieNode<T> child = children.get(c);
        if (child == null) {
            child = new TrieNode<>(c, this);
            children.put(c, child);
        }
        return child;
    }

    public void removeChild(char c) {
        children.remove(c);
    }

    public boolean hasChildren() {
        return !children.isEmpty();
    }
}

