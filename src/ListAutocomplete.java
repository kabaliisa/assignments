import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class ListAutocomplete {
    private ArrayList<Entry> entries;

    private static class Entry implements Comparable<Entry> {
        String word;
        long weight;

        Entry(long weight, String word) {
            this.weight = weight;
            this.word = word;
        }

        @Override
        public int compareTo(Entry other) {
            if (weight != other.weight) {
                return Long.compare(other.weight, weight);
            }
            return word.compareTo(other.word);
        }
    }

    public ListAutocomplete(String filename) throws FileNotFoundException {
        entries = new ArrayList<>();
        loadWords(filename);
    }

    private void loadWords(String filename) throws FileNotFoundException {
        Scanner input = new Scanner(new File(filename));

        while (input.hasNext()) {
            long weight = input.nextLong();
            String word = input.next();
            entries.add(new Entry(weight, word));
        }

        input.close();
    }

    public ArrayList<String> getSuggestions(String prefix, int max) {
        ArrayList<Entry> matches = new ArrayList<>();

        for (Entry entry : entries) {
            if (entry.word.startsWith(prefix)) {
                matches.add(entry);
            }
        }

        Collections.sort(matches);

        ArrayList<String> suggestions = new ArrayList<>();
	for (int i = 0; i < matches.size() && i < max; i++) {
	    suggestions.add(matches.get(i).word);
        }

        return suggestions;
    }
}
