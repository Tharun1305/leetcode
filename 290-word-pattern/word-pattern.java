class Solution {
    public boolean wordPattern(String pattern, String s) {
        String[] words = s.split(" ");
        if (pattern.length() != words.length) return false;
        java.util.Map<Character, String> pToW = new java.util.HashMap<>();
        java.util.Map<String, Character> wToP = new java.util.HashMap<>();
        for (int i = 0; i < pattern.length(); ++i) {
            char c = pattern.charAt(i);
            String w = words[i];
            if (pToW.containsKey(c) && !pToW.get(c).equals(w)) return false;
            if (wToP.containsKey(w) && wToP.get(w) != c) return false;
            pToW.put(c, w);
            wToP.put(w, c);
        }
        return true;
    }
}