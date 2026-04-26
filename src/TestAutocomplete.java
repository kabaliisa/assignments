import java.io.FileNotFoundException;
import java.util.ArrayList;

public class TestAutocomplete {

    public static void main(String[] args) throws FileNotFoundException {
        String filename = "wiktionary.txt";

        System.out.println("=== Trie and TrieAutocomplete: basic tests ===");
        testTrie();
        testTrieAutocomplete(filename);
        System.out.println("\nAll tests completed.");
    }

    // ------------------------------------------------------------
    // 1) Trie tests
    // ------------------------------------------------------------
    private static void testTrie() {
        Trie<Long> trie = new Trie<>();

        trie.insert("cat", 15L);
        trie.insert("car", 25L);
        trie.insert("cart", 10L);
        trie.insert("dog", 30L);

        check(trie.search("cat") != null, "trie test: search finds inserted word");
        check(trie.search("ca") != null, "trie test: search finds prefix node");
        check(trie.search("cow") == null, "trie test: search returns null for missing word");

        check(trie.contains("cat"), "trie test: contains returns true for inserted word");
        check(!trie.contains("ca"), "trie test: contains returns false for prefix only");
        check(!trie.contains("cow"), "trie test: contains returns false for missing word");

        TrieNode<Long> node = trie.search("car");
        check(node != null && node.getValue() == 25L,
              "trie test: terminal node stores correct value");

        check(trie.remove("cart"), "trie test: remove returns true for existing leaf");
        check(!trie.contains("cart"), "trie test: removed leaf no longer contained");
        check(trie.contains("car"), "trie test: removing leaf does not remove prefix word");

        check(trie.remove("car"), "trie test: remove returns true for existing prefix word");
        check(!trie.contains("car"), "trie test: removed prefix word no longer contained");
        check(trie.contains("cat"), "trie test: sibling word still contained after remove");

        check(!trie.remove("zebra"), "trie test: remove returns false for missing word");

    }

    // ------------------------------------------------------------
    // 2) TrieAutocomplete tests
    // ------------------------------------------------------------
    private static void testTrieAutocomplete(String filename) throws FileNotFoundException {
        TrieAutocomplete trieAuto = new TrieAutocomplete(filename);
        ListAutocomplete listAuto = new ListAutocomplete(filename);

        checkSameSuggestions(trieAuto, listAuto, "a", 10,
			     "autocomplete test: trie and list agree for prefix a");
        checkSameSuggestions(trieAuto, listAuto, "an", 10,
			     "autocomplete test: trie and list agree for prefix an");
        checkSameSuggestions(trieAuto, listAuto, "pre", 10,
			     "autocomplete test: trie and list agree for prefix pre");
        checkSameSuggestions(trieAuto, listAuto, "comp", 10,
			     "autocomplete test: trie and list agree for prefix comp");
        checkSameSuggestions(trieAuto, listAuto, "trans", 10,
			     "autocomplete test: trie and list agree for prefix trans");
        checkSameSuggestions(trieAuto, listAuto, "zzzz", 10,
			     "autocomplete test: trie and list agree for missing prefix");

        ArrayList<String> limited = trieAuto.getSuggestions("a", 5);
        check(limited.size() <= 5,
              "autocomplete test: max limits number of returned suggestions");
    }

    // ------------------------------------------------------------
    // Helpers
    // ------------------------------------------------------------
    private static void checkSameSuggestions(TrieAutocomplete trieAuto,
                                             ListAutocomplete listAuto,
                                             String prefix,
                                             int max,
                                             String message) {
        ArrayList<String> trieResult = trieAuto.getSuggestions(prefix, max);
        ArrayList<String> listResult = listAuto.getSuggestions(prefix, max);
        check(trieResult.equals(listResult), message);
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new RuntimeException("FAILED: " + message);
        }
        System.out.println("PASS: " + message);
    }
}
