package apnaCollege.CollectionFrameWorks.Trie;

import java.util.Arrays;

class Trie {
    static class Node {
        Node[] children;
        boolean endOfWord;

        public Node() {
            children = new Node[26];
            Arrays.fill(children, null);
            endOfWord = false;
        }
    }

    static Node root = new Node();

    public void insert(String word) {
        Node curr = root;

        for (int i = 0; i < word.length(); i++) {
            int idx = word.charAt(i) - 'a';

            if (curr.children[idx] == null) {
                curr.children[idx] = new Node();
            }

            if (i == word.length() - 1) {
                curr.children[idx].endOfWord = true;
            }

            curr = curr.children[idx];
        }
    }

    public boolean search(String key) {
        Node curr = root;

        for (int i = 0; i < key.length(); i++) {
            int idx = key.charAt(i) - 'a';

            if (curr.children[idx] == null) {
                return false;
            }

            if (i == key.length() - 1 && !curr.children[idx].endOfWord) {
                return false;
            }
            curr = curr.children[idx];
        }

        return true;
    }
}

public class TrieImp {
    public static void main(String[] args) {
        String[] words = {"the", "a", "there", "their", "any"};

        Trie trie = new Trie();

        for (String word : words) {
            trie.insert(word);
        }

        System.out.println(trie.search("there"));
        System.out.println(trie.search("an"));
    }
}
