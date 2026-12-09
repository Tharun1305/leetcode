import java.util.concurrent.ThreadLocalRandom;

class Solution {
    private final double r, cx, cy;

    public Solution(double radius, double x_center, double y_center) {
        this.r = radius;
        this.cx = x_center;
        this.cy = y_center;
    }

    public double[] randPoint() {
        ThreadLocalRandom rng = ThreadLocalRandom.current();
        while (true) {
            double dx = rng.nextDouble(-r, r);
            double dy = rng.nextDouble(-r, r);
            if (dx * dx + dy * dy <= r * r) return new double[]{cx + dx, cy + dy};
        }
    }
}