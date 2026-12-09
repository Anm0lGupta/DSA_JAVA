class Solution {

    private static class TrieNode {
        TrieNode[] children = new TrieNode[2];
    }

    private final TrieNode root = new TrieNode();

    public int findMaximumXOR(int[] nums) {
        for (int num : nums) {
            insert(num);
        }

        int maxXor = 0;
        for (int num : nums) {
            maxXor = Math.max(maxXor, getMaxXor(num));
        }
        return maxXor;
    }

    private void insert(int num) {
        TrieNode curr = root;
        for (int i = 30; i >= 0; i--) {
            int bit = (num >> i) & 1;
            if (curr.children[bit] == null) {
                curr.children[bit] = new TrieNode();
            }
            curr = curr.children[bit];
        }
    }

    private int getMaxXor(int num) {
        TrieNode curr = root;
        int currXor = 0;
        for (int i = 30; i >= 0; i--) {
            int bit = (num >> i) & 1;
            int opposite = 1 - bit;
            if (curr.children[opposite] != null) {
                currXor |= (1 << i);
                curr = curr.children[opposite];
            } else {
                curr = curr.children[bit];
            }
        }
        return currXor;
    }
}