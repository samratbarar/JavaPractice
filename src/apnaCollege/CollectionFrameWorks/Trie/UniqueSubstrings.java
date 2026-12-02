package apnaCollege.CollectionFrameWorks.Trie;

public class UniqueSubstrings {
    public static void main(String[] args) {
        String word = "ababa";
        String[] suffix = new String[word.length()];
        Trie trie = new Trie();

        for (int i = 0; i < suffix.length; i++) {
            suffix[i] = word.substring(i);
        }

        for (String s : suffix) {
            trie.insert(s);
        }

        System.out.println(countNode(Trie.root));
    }

    private static int countNode(Trie.Node node) {
        if (node == null) {
            return 0;
        }

        int count = 0;

        for (int i = 0; i < 26; i++) {
            if (node.children[i] != null) {
                count += countNode(node.children[i]);
            }
        }

        return count + 1;
    }
}
