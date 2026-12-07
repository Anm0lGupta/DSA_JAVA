class Solution {
    public String replaceWords(List<String> dictionary, String sentence) {
        Trie trie = new Trie();
        for (String rootWord : dictionary) {
            trie.insert(rootWord);
        }
        String[] words = sentence.split(" ");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < words.length; i++) {
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(trie.findRoot(words[i]));
        }
        return sb.toString();
    }
}
class Trie{
    static class TrieNode{
        TrieNode[] children = new TrieNode[26];
        boolean isEndOfWord;
    }
    private final TrieNode root = new TrieNode();
    public void insert(String word)
    {
        TrieNode curr = root;
        for(int i=0; i<word.length(); i++)
        {
            int idx = word.charAt(i) - 'a';
            if(curr.children[idx] == null)
            {
                curr.children[idx] = new TrieNode();
            }
            curr = curr.children[idx];
        }
        curr.isEndOfWord = true;
    }
    public String findRoot(String word)
    {
        TrieNode curr = root;
        for(int i=0; i<word.length(); i++)
        {
            int idx = word.charAt(i) - 'a';
            if(curr.children[idx] == null)
            {
                return word;
            }
            curr = curr.children[idx];
            if(curr.isEndOfWord)
            {
                return word.substring(0, i+1);
            }
        }
        return word;
    }
}