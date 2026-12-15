class Solution {
    public int[] smallestSufficientTeam(String[] req_skills, List<List<String>> people) {
        int n = req_skills.length;
        int m = people.size();

        Map<String, Integer> map = new HashMap<>();

        for (int i = 0; i < n; ++i)
            map.put(req_skills[i], i);

        int[] skills = new int[m];

        for (int i = 0; i < m; ++i) {
            for (String skill : people.get(i)) {
                if (map.containsKey(skill))
                    skills[i] |= 1 << map.get(skill);
            }
        }

        int total = 1 << n;
        int[] dp = new int[total];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;

        List<Integer>[] team = new List[total];
        team[0] = new ArrayList<>();

        for (int i = 0; i < m; ++i) {
            for (int mask = 0; mask < total; ++mask) {
                if (dp[mask] == Integer.MAX_VALUE) continue;

                int newMask = mask | skills[i];

                if (dp[newMask] > dp[mask] + 1) {
                    dp[newMask] = dp[mask] + 1;
                    team[newMask] = new ArrayList<>(team[mask]);
                    team[newMask].add(i);
                }
            }
        }

        return team[total - 1].stream().mapToInt(Integer::intValue).toArray();
    }
}