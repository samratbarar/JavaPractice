package apnaCollege.CollectionFrameWorks.Trie;

public class WordBreak {
    static Trie trie = new Trie();

    public static boolean wordbreak(String key) {
        if (key.isEmpty()) {
            return true;
        }

        for (int i = 1; i <= key.length(); i++) {
            String key1 = key.substring(0, i);
            String key2 = key.substring(i);

            if (trie.search(key1) && wordbreak(key2)) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        String[] words = {"i", "like","sam", "samsung", "ice"};

        for (String word : words) {
            trie.insert(word);
        }

        System.out.println(wordbreak("ilikesamsung"));
    }
}
