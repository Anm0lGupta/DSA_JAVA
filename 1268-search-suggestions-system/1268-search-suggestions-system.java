class Solution {

    private static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isEndOfWord;
    }

    private final TrieNode root = new TrieNode();

    public List<List<String>> suggestedProducts(String[] products, String searchWord) {
        for (String product : products) {
            TrieNode curr = root;
            for (int i = 0; i < product.length(); i++) {
                int idx = product.charAt(i) - 'a';
                if (curr.children[idx] == null) {
                    curr.children[idx] = new TrieNode();
                }
                curr = curr.children[idx];
            }
            curr.isEndOfWord = true;
        }

        List<List<String>> result = new ArrayList<>();
        TrieNode curr = root;
        StringBuilder prefix = new StringBuilder();

        for (int i = 0; i < searchWord.length(); i++) {
            char ch = searchWord.charAt(i);
            prefix.append(ch);

            if (curr != null) {
                curr = curr.children[ch - 'a'];
            }

            List<String> suggestions = new ArrayList<>();
            if (curr != null) {
                dfs(curr, prefix, suggestions);
            }
            result.add(suggestions);
        }

        return result;
    }

    private void dfs(TrieNode node, StringBuilder path, List<String> suggestions) {
        if (suggestions.size() == 3) {
            return;
        }
        if (node.isEndOfWord) {
            suggestions.add(path.toString());
        }

        for (int i = 0; i < 26; i++) {
            if (node.children[i] != null) {
                path.append((char) ('a' + i));
                dfs(node.children[i], path, suggestions);
                path.deleteCharAt(path.length() - 1);
            }
        }
    }
}