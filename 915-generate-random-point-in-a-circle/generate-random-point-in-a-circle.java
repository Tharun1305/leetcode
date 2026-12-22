class Solution {
    double r,x,y;
    java.util.Random rng=new java.util.Random();
    public Solution(double radius,double x_center,double y_center) {
        r=radius;x=x_center;y=y_center;
    }
    public double[] randPoint() {
        double ang=rng.nextDouble()*2*Math.PI;
        double dist=r*Math.sqrt(rng.nextDouble());
        return new double[]{x+dist*Math.cos(ang),y+dist*Math.sin(ang)};
    }
}