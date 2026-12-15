class Solution {
    public int longestDecomposition(String text) {
        int left = 0, right = text.length(), count = 0;
        StringBuilder a = new StringBuilder(), b = new StringBuilder();

        while (right - left >= 2) {
            a.append(text.charAt(left++));
            b.insert(0, text.charAt(--right));

            if (a.toString().equals(b.toString())) {
                count += 2;
                a.setLength(0);
                b.setLength(0);
            }
        }

        if (a.length() > 0 || left < right) ++count;

        return count;
    }
}