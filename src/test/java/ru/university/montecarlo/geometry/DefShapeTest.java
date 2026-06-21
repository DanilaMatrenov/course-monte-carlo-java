package ru.university.montecarlo.geometry;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DefShapeTest {

    private static final double EPSILON = 1e-6;

    @Test
    void shouldContainPointInsideLeftTriangle() {
        DefShape shape = new DefShape();

        Point point = new Point(5.0, 1.0);

        assertTrue(shape.contains(point));
    }

    @Test
    void shouldContainPointInsideRightArcRegion() {
        DefShape shape = new DefShape();

        Point point = new Point(10.0, 4.0);

        assertTrue(shape.contains(point));
    }

    @Test
    void shouldNotContainPointOutsideBoundingBox() {
        DefShape shape = new DefShape();

        Point point = new Point(20.0, 2.0);

        assertFalse(shape.contains(point));
    }

    @Test
    void shouldNotContainPointAboveLeftBoundaryLine() {
        DefShape shape = new DefShape();

        Point point = new Point(5.0, 5.0);

        assertFalse(shape.contains(point));
    }

    @Test
    void shouldReturnCorrectBoundingBox() {
        DefShape shape = new DefShape();
        BoundingBox box = shape.getBoundingBox();

        assertEquals(4.0, box.getMinX(), EPSILON);
        assertEquals(15.0, box.getMaxX(), EPSILON);
        assertEquals(0.0, box.getMinY(), EPSILON);
        assertEquals(8.0, box.getMaxY(), EPSILON);
    }

    @Test
    void shouldCalculateExactArea() {
        DefShape shape = new DefShape();

        double expectedTriangleArea = 0.5 * (7.0 - 4.0) * 8.0;
        double expectedQuarterCircleArea = Math.PI * 8.0 * 8.0 / 4.0;
        double expectedArea = expectedTriangleArea + expectedQuarterCircleArea;

        assertEquals(expectedArea, shape.getExactArea(), EPSILON);
    }
}