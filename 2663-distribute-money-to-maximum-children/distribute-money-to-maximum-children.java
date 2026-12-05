class Solution {
    public int distMoney(int money, int children) {

        if (money < children) {
            return -1;
        }

        int max = Math.min(money / 8, children);

        while (money - max * 8 < children - max) {
            max--;
        }

        int remainingMoney = money - max * 8;
        int remainingChildren = children - max;

        if (remainingChildren == 0 && remainingMoney > 0) {
            max--;
        } else if (remainingChildren == 1 && remainingMoney == 4) {
            max--;
        }

        return max;
    }
}