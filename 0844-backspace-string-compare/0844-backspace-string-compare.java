class Solution {
    public boolean backspaceCompare(String s, String t) {
        StringBuilder Sb1 = new StringBuilder();
        for(char c : s.toCharArray())
        {
            if(c != '#')
            {
                Sb1.append(c);
            }
            else if(Sb1.length() > 0)
            {
                Sb1.deleteCharAt(Sb1.length() - 1);
            }
        }
        StringBuilder Sb2 = new StringBuilder();
        for(char c : t.toCharArray())
        {
            if(c != '#')
            {
                Sb2.append(c);
            }
            else if(Sb2.length() > 0)
            {
                Sb2.deleteCharAt(Sb2.length() - 1);
            }
        }
        return Sb1.toString().equals(Sb2.toString());
    }
}