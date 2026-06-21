package ru.university.montecarlo.geometry;

public class CircularArc {

    private final Point center;
    private final double radius;
    private final double startAngle;
    private final double endAngle;

    public CircularArc(Point center, double radius, double startAngle, double endAngle) {
        if (center == null) {
            throw new IllegalArgumentException("Center must not be null");
        }
        if (radius <= 0.0) {
            throw new IllegalArgumentException("Radius must be greater than zero");
        }

        this.center = center;
        this.radius = radius;
        this.startAngle = startAngle;
        this.endAngle = endAngle;
    }

    public Point getCenter() {
        return center;
    }

    public double getRadius() {
        return radius;
    }

    public double getStartAngle() {
        return startAngle;
    }

    public double getEndAngle() {
        return endAngle;
    }

    public double length() {
        return radius * Math.abs(endAngle - startAngle);
    }

    public boolean contains(Point point, double epsilon) {
        double dx = point.getX() - center.getX();
        double dy = point.getY() - center.getY();

        double distance = Math.sqrt(dx * dx + dy * dy);
        if (Math.abs(distance - radius) > epsilon) {
            return false;
        }

        double angle = Math.atan2(dy, dx);
        angle = normalizeAngle(angle);

        double normalizedStart = normalizeAngle(startAngle);
        double normalizedEnd = normalizeAngle(endAngle);

        if (normalizedStart <= normalizedEnd) {
            return angle >= normalizedStart - epsilon && angle <= normalizedEnd + epsilon;
        }

        return angle >= normalizedStart - epsilon || angle <= normalizedEnd + epsilon;
    }

    public boolean isInsideCircle(Point point) {
        double dx = point.getX() - center.getX();
        double dy = point.getY() - center.getY();
        return dx * dx + dy * dy <= radius * radius;
    }

    public Point getPointAtAngle(double angle) {
        double x = center.getX() + radius * Math.cos(angle);
        double y = center.getY() + radius * Math.sin(angle);
        return new Point(x, y);
    }

    private double normalizeAngle(double angle) {
        double twoPi = 2.0 * Math.PI;
        double normalized = angle % twoPi;
        if (normalized < 0) {
            normalized += twoPi;
        }
        return normalized;
    }

    @Override
    public String toString() {
        return "CircularArc{" +
                "center=" + center +
                ", radius=" + radius +
                ", startAngle=" + startAngle +
                ", endAngle=" + endAngle +
                '}';
    }
}