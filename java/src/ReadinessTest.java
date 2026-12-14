/** Plain-Java test (no framework). Run with assertions: java -ea -cp out ReadinessTest */
public class ReadinessTest {
    public static void main(String[] args) {
        assert Readiness.score(5, 5, 5, 5) == 100.0 : "max score";
        assert Readiness.score(0, 0, 0, 0) == 0.0 : "min score";
        assert Readiness.score(5, 0, 0, 0) == 30.0 : "collab weight";
        System.out.println("ReadinessTest passed");
    }
}
