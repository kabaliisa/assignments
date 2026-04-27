import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.PriorityQueue;
import java.util.Scanner;

// TrieAutocomplete: autocomplete system using a trie data structure
public class TrieAutocomplete {
    private Trie<Long> trie;

    private static class Suggestion implements Comparable<Suggestion> {
        private String word;
        private long weight;

        Suggestion(String word, long weight) {
            this.word = word;
            this.weight = weight;
        }

        @Override
        public int compareTo(Suggestion other) {
            if (weight != other.weight) {
                return Long.compare(other.weight, weight);
            }
            return word.compareTo(other.word);
        }
    }
    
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
        ArrayList<String> suggestions = new ArrayList<>();
        if (max <= 0) {
            return suggestions;
        }

        TrieNode<Long> prefixNode = trie.search(prefix);
        if (prefixNode == null) {
            return suggestions;
        }

        PriorityQueue<Suggestion> bestMatches = new PriorityQueue<>(
                (first, second) -> {
                    if (first.weight != second.weight) {
                        return Long.compare(first.weight, second.weight);
                    }
                    return second.word.compareTo(first.word);
                }
        );

        collectSuggestions(prefixNode, new StringBuilder(prefix), bestMatches, max);

        ArrayList<Suggestion> ordered = new ArrayList<>(bestMatches);
        Collections.sort(ordered);

        for (Suggestion suggestion : ordered) {
            suggestions.add(suggestion.word);
        }

        return suggestions;
    }

    private void collectSuggestions(TrieNode<Long> node,
                                    StringBuilder word,
                                    PriorityQueue<Suggestion> bestMatches,
                                    int max) {
        if (node.isWord()) {
            addSuggestion(bestMatches, new Suggestion(word.toString(), node.getValue()), max);
        }

        for (TrieNode<Long> child : node.getChildren().values()) {
            word.append(child.getKey());
            collectSuggestions(child, word, bestMatches, max);
            word.deleteCharAt(word.length() - 1);
        }
    }

    private void addSuggestion(PriorityQueue<Suggestion> bestMatches,
                               Suggestion candidate,
                               int max) {
        if (bestMatches.size() < max) {
            bestMatches.add(candidate);
            return;
        }

        Suggestion worst = bestMatches.peek();
        if (candidate.compareTo(worst) < 0) {
            bestMatches.poll();
            bestMatches.add(candidate);
        }
    }
}
