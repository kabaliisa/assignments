import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class ExperimentalAnalysis {

    private static final String DICTIONARY_FILE = "wiktionary.txt";
    private static final int MAX_SUGGESTIONS = 10;
    private static final int PREFIXES_PER_LENGTH = 20;
    private static final int TRIALS = 200;

    public static void main(String[] args) throws FileNotFoundException {
        if (args.length != 1) {
            System.out.println("Usage: java ExperimentalAnalysis <studentID>");
            return;
        }

        int seed = Integer.parseInt(args[0]);
        Random rand = new Random(seed);

        ArrayList<String> words = loadWords(DICTIONARY_FILE);
        ListAutocomplete listAuto = new ListAutocomplete(DICTIONARY_FILE);
        TrieAutocomplete trieAuto = new TrieAutocomplete(DICTIONARY_FILE);

        System.out.println("Autocomplete Experimental Analysis");
        System.out.println("Seed: " + seed);
        System.out.println();

	// Detailed table
        System.out.printf("%-10s %-6s %-10s %-12s %-12s%n",
                          "prefix", "len", "matches", "list ms", "trie ms");

        // For summary
        double[] totalMatches = new double[6];
        double[] totalList = new double[6];
        double[] totalTrie = new double[6];
        int[] counts = new int[6];

        for (int length = 1; length <= 5; length++) {
            HashSet<String> used = new HashSet<>();

            for (int i = 0; i < PREFIXES_PER_LENGTH; i++) {
                String word = words.get(rand.nextInt(words.size()));
                if (word.length() < length) {
                    i--;
                    continue;
                }

                String prefix = word.substring(0, length);
                if (used.contains(prefix)) {
                    i--;
                    continue;
                }
                used.add(prefix);

                int matches = listAuto.getSuggestions(prefix, Integer.MAX_VALUE).size();

		long start = System.nanoTime();
                for (int t = 0; t < TRIALS; t++) {
                    listAuto.getSuggestions(prefix, MAX_SUGGESTIONS);
                }
                long listTime = System.nanoTime() - start;

                start = System.nanoTime();
                for (int t = 0; t < TRIALS; t++) {
                    trieAuto.getSuggestions(prefix, MAX_SUGGESTIONS);
                }
                long trieTime = System.nanoTime() - start;

                double listMs = listTime / 1_000_000.0 / TRIALS;
                double trieMs = trieTime / 1_000_000.0 / TRIALS;

                System.out.printf("%-10s %-6d %-10d %-12.4f %-12.4f%n",
                                  prefix, length, matches, listMs, trieMs);

                totalMatches[length] += matches;
                totalList[length] += listMs;
                totalTrie[length] += trieMs;
                counts[length]++;
            }
        }

	// Summary table
        System.out.println("\n=== Summary by Prefix Length ===");
        System.out.printf("%-6s %-12s %-12s %-12s%n",
                          "len", "avg matches", "list ms", "trie ms");

        for (int length = 1; length <= 5; length++) {
            double avgMatches = totalMatches[length] / counts[length];
            double avgList = totalList[length] / counts[length];
            double avgTrie = totalTrie[length] / counts[length];

            System.out.printf("%-6d %-12.2f %-12.4f %-12.4f%n",
                              length, avgMatches, avgList, avgTrie);
        }
    }

    private static ArrayList<String> loadWords(String filename) throws FileNotFoundException {
        ArrayList<String> words = new ArrayList<>();
        Scanner input = new Scanner(new File(filename));

        while (input.hasNext()) {
            input.nextLong(); // skip weight
            String word = input.next();
            words.add(word);
        }

        input.close();
        return words;
    }
} 
