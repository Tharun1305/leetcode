class Solution extends SolBase {
    public int rand10() {
        while (true) {
            int idx = (rand7() - 1) * 7 + rand7();
            if (idx <= 40) return (idx - 1) % 10 + 1;
        }
    }
}