class MyCalendarThree {
    private TreeMap<Integer, Integer> timeline;
    public MyCalendarThree() {
        timeline = new TreeMap<>();
    }
    public int book(int startTime, int endTime) {
        timeline.put(startTime, timeline.getOrDefault(startTime, 0) + 1);
        timeline.put(endTime, timeline.getOrDefault(endTime, 0) - 1);
        int active = 0;
        int maxBooking = 0;
        for (int delta : timeline.values()) {
            active += delta;
            if (active > maxBooking) {
                maxBooking = active;
            }
        }
        return maxBooking;
    }
}