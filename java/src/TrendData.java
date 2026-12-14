import java.util.List;

public final class TrendData {
    private TrendData() {}

    public static final List<Trend> ALL = List.of(
        new Trend(1, "Culture will set the speed limit",
            "AI speeds up individuals; making the whole enterprise faster is harder.",
            List.of(
                new Insight.Stat("Executives demanding more productivity in 2027", 96),
                new Insight.Stat("Employees finding peers more frustrating than AI", 61),
                new Insight.Action("Build an outcomes-focused culture with shared end-to-end success measures."),
                new Insight.Action("Create mechanisms to spread better workflows and lessons across the enterprise."))),
        new Trend(2, "AI productivity gains will come at a higher cost",
            "Token spend and infrastructure constraints make AI value harder to translate into outcomes.", List.of()),
        new Trend(3, "Every AI strategy will need an exit plan",
            "Vendors, models and platforms will shift, so strategies need a way out.", List.of()),
        new Trend(4, "AI authority will outpace security",
            "AI is gaining authority faster than security controls are maturing.", List.of()),
        new Trend(5, "Quantum value will come from efficiently tackling complex problems",
            "Quantum value comes from focusing on the complex problems it handles efficiently.", List.of())
    );
}
