class Solution {
    public boolean isAdditiveNumber(String num) {
        int n = num.length();

        for (int i = 1; i <= n / 2; ++i) {
            if (num.charAt(0) == '0' && i > 1) break;

            for (int j = 1; Math.max(i, j) <= n - i - j; ++j) {
                if (num.charAt(i) == '0' && j > 1) break;

                if (check(num, 0, i, i + j)) return true;
            }
        }

        return false;
    }

    private boolean check(String num, int i, int j, int k) {
        String a = num.substring(i, j);
        String b = num.substring(j, k);

        while (k < num.length()) {
            String sum = add(a, b);

            if (!num.startsWith(sum, k)) return false;

            k += sum.length();
            a = b;
            b = sum;
        }

        return true;
    }

    private String add(String a, String b) {
        StringBuilder result = new StringBuilder();
        int i = a.length() - 1, j = b.length() - 1, carry = 0;

        while (i >= 0 || j >= 0 || carry > 0) {
            int sum = carry;

            if (i >= 0) sum += a.charAt(i--) - '0';
            if (j >= 0) sum += b.charAt(j--) - '0';

            result.append(sum % 10);
            carry = sum / 10;
        }

        return result.reverse().toString();
    }
}