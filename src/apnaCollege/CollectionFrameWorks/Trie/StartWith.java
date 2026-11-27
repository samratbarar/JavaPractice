package apnaCollege.CollectionFrameWorks.Trie;

public class StartWith {
    static Trie trie = new Trie();

    public static boolean startsWith(String key) {
        Trie.Node curr = Trie.root;

        for (char letter : key.toCharArray()) {
            int idx = letter - 'a';

            if (curr.children[idx] == null) {
                return false;
            }

            curr = curr.children[idx];
        }

        return true;
    }

    public static void main(String[] args) {
        String[] words = {"apple", "app", "mango", "man", "woman"};

        for (String word : words) {
            trie.insert(word);
        }

        System.out.println(startsWith("app"));
        System.out.println(startsWith("moon"));
    }
}
