class WordDictionary {
    static class TrieNode{
        TrieNode[] children = new TrieNode[26];
        boolean isEndOfWord;
    }
    private final TrieNode root;
    public WordDictionary() {
        root = new TrieNode();
    }
    
    public void addWord(String word) {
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
    
    public boolean search(String word) {
        return dfs(word, 0, root);
    }
    private boolean dfs(String word, int index, TrieNode curr)
    {
        if(index == word.length())
        {
            return curr.isEndOfWord;
        }
        char ch = word.charAt(index);
        if(ch != '.')
        {
            int idx = ch - 'a';
            if(curr.children[idx] == null)
            {
                return false;
            }
            return dfs(word, index+1, curr.children[idx]);
        }
        for(TrieNode child : curr.children)
        {
            if(child != null && dfs(word, index+1, child))
            {
                return true;
            }
        }
        return false;
    }
}

/**
 * Your WordDictionary object will be instantiated and called as such:
 * WordDictionary obj = new WordDictionary();
 * obj.addWord(word);
 * boolean param_2 = obj.search(word);
 */