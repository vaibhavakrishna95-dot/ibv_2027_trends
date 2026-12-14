import java.util.List;

public record Trend(int id, String title, String summary, List<Insight> insights) {}
