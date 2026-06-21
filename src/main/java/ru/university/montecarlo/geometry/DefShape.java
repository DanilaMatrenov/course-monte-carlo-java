package ru.university.montecarlo.geometry;

public class DefShape implements Shape {

    private final Point f;
    private final Point e;
    private final Point d;

    private final Point circleCenter;
    private final double radius;

    private final BoundingBox boundingBox;

    public DefShape() {
        this.f = new Point(4.0, 0.0);
        this.e = new Point(7.0, 8.0);
        this.d = new Point(15.0, 0.0);

        this.circleCenter = new Point(7.0, 0.0);
        this.radius = 8.0;

        this.boundingBox = new BoundingBox(
                f.getX(),
                d.getX(),
                0.0,
                e.getY()
        );
    }

    @Override
    public boolean contains(Point point) {
        if (!boundingBox.contains(point)) {
            return false;
        }

        double x = point.getX();
        double y = point.getY();

        if (x <= e.getX()) {
            return y <= getLineFEY(x);
        }

        return isInsideCircle(point);
    }

    @Override
    public double getExactArea() {
        double leftTriangleArea = 0.5
                * (e.getX() - f.getX())
                * e.getY();

        double rightQuarterCircleArea =
                Math.PI * radius * radius / 4.0;

        return leftTriangleArea + rightQuarterCircleArea;
    }

    @Override
    public BoundingBox getBoundingBox() {
        return boundingBox;
    }

    private double getLineFEY(double x) {
        double x1 = f.getX();
        double y1 = f.getY();
        double x2 = e.getX();
        double y2 = e.getY();

        return y1 + (y2 - y1) * (x - x1) / (x2 - x1);
    }

    private boolean isInsideCircle(Point point) {
        double dx = point.getX() - circleCenter.getX();
        double dy = point.getY() - circleCenter.getY();

        return dx * dx + dy * dy <= radius * radius;
    }

    @Override
    public String toString() {
        return "DefShape{" +
                "f=" + f +
                ", e=" + e +
                ", d=" + d +
                ", circleCenter=" + circleCenter +
                ", radius=" + radius +
                '}';
    }
}