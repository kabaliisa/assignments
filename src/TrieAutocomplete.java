import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

// TrieAutocomplete: autocomplete system using a trie data structure
public class TrieAutocomplete {
    private Trie<Long> trie;
    
    // ----------------------------
    // Constructor
    // ----------------------------
    public TrieAutocomplete(String filename) throws FileNotFoundException {
        trie = new Trie<>();
        loadWords(filename);
    }

    // loadWords(filename): load dictionary file into trie
    private void loadWords(String filename) throws FileNotFoundException {
        Scanner input = new Scanner(new File(filename));

        while (input.hasNext()) {
            long value = input.nextLong();
            String word = input.next();
            trie.insert(word, value);
        }

        input.close();
    }

    // getSuggestions(prefix, max): return a list of up to max words
    // beginning with prefix with the highest weight
    public ArrayList<String> getSuggestions(String prefix, int max) {
	// TODO: implement getSuggestions(prefix, max)
    }

}
