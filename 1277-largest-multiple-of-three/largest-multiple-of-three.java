class Solution {
    public String largestMultipleOfThree(int[] digits) {
        int[] count = new int[10];
        int sum = 0;
        for (int d : digits) {
            ++count[d];
            sum += d;
        }
        if (sum % 3 == 1) {
            if (remove(count, 1)) {} 
            else {
                remove(count, 2);
                remove(count, 2);
            }
        } else if (sum % 3 == 2) {
            if (remove(count, 2)) {}
            else {
                remove(count, 1);
                remove(count, 1);
            }
        }
        StringBuilder ans = new StringBuilder();
        for (int i = 9; i >= 0; --i) {
            while (count[i]-- > 0) ans.append(i);
        }
        if (ans.length() == 0) return "";
        if (ans.charAt(0) == '0') return "0";
        return ans.toString();
    }

    private boolean remove(int[] count, int remainder) {
        for (int i = remainder; i <= 9; i += 3) {
            if (count[i] > 0) {
                --count[i];
                return true;
            }
        }
        return false;
    }
}