package apnaCollege.CollectionFrameWorks.Trie;

public class LongestWordWithAllPre {
    static String ans;

    public static void main(String[] args) {
        String[] words = {"a", "ap", "app", "appl", "apply", "banana", "apple"};
        Trie trie = new Trie();

        for (String word : words) {
            trie.insert(word);
        }

        ans = "";
        longestWord(Trie.root, new StringBuilder());
        System.out.println(ans);
    }

    private static void longestWord(Trie.Node node, StringBuilder sb) {
        if (node == null) {
            return;
        }

        for (int i = 0; i < 26; i++) {
            if (node.children[i] != null && node.children[i].endOfWord) {
                sb.append((char)(i + 'a'));

                if (sb.length() > ans.length()) {
                    ans = sb.toString();
                }
                longestWord(node.children[i], sb);
                sb.deleteCharAt(sb.length() - 1);
            }
        }
    }
}
