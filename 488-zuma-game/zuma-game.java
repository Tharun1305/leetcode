class Solution {
    public int findMinStep(String board, String hand) {
        char[] handArr = hand.toCharArray();
        Arrays.sort(handArr);
        String sortedHand = new String(handArr);
        Queue<String[]> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();
        queue.offer(new String[]{board, sortedHand, "0"});
        visited.add(board + "#" + sortedHand);
        while (!queue.isEmpty()) {
            String[] curr = queue.poll();
            String currBoard = curr[0];
            String currHand = curr[1];
            int steps = Integer.parseInt(curr[2]);
            for (int i = 0; i <= currBoard.length(); ++i) {
                for (int j = 0; j < currHand.length(); ++j) {
                    if (j > 0 && currHand.charAt(j) == currHand.charAt(j - 1)) {
                        continue;
                    }
                    if (i > 0 && currBoard.charAt(i - 1) == currHand.charAt(j)) {
                        continue;
                    }
                    boolean pick = false;
                    if (i < currBoard.length() && currBoard.charAt(i) == currHand.charAt(j)) {
                        pick = true;
                    }
                    if (i > 0 && i < currBoard.length() && currBoard.charAt(i - 1) == currBoard.charAt(i) && currBoard.charAt(i) != currHand.charAt(j)) {
                        pick = true;
                    }
                    if (pick) {
                        String nextBoard = clean(currBoard.substring(0, i) + currHand.charAt(j) + currBoard.substring(i));
                        if (nextBoard.isEmpty()) {
                            return steps + 1;
                        }
                        String nextHand = currHand.substring(0, j) + currHand.substring(j + 1);
                        String state = nextBoard + "#" + nextHand;
                        if (!visited.contains(state)) {
                            visited.add(state);
                            queue.offer(new String[]{nextBoard, nextHand, String.valueOf(steps + 1)});
                        }
                    }
                }
            }
        }
        return -1;
    }

    private String clean(String board) {
        int i = 0;
        while (i < board.length()) {
            int j = i;
            while (j < board.length() && board.charAt(j) == board.charAt(i)) {
                ++j;
            }
            if (j - i >= 3) {
                return clean(board.substring(0, i) + board.substring(j));
            }
            i = j;
        }
        return board;
    }
}