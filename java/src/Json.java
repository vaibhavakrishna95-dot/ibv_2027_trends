import java.util.List;
import java.util.stream.Collectors;

/** Minimal dependency-free JSON writer using pattern matching on the sealed Insight type. */
public final class Json {
    private Json() {}

    static String esc(String s) {
        return s.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n");
    }

    public static String of(Insight i) {
        return switch (i) {
            case Insight.Stat s -> "{\"type\":\"stat\",\"label\":\"%s\",\"percent\":%d}".formatted(esc(s.label()), s.percent());
            case Insight.Action a -> "{\"type\":\"action\",\"text\":\"%s\"}".formatted(esc(a.text()));
        };
    }

    public static String of(Trend t) {
        String ins = t.insights().stream().map(Json::of).collect(Collectors.joining(","));
        return "{\"id\":%d,\"title\":\"%s\",\"summary\":\"%s\",\"insights\":[%s]}"
            .formatted(t.id(), esc(t.title()), esc(t.summary()), ins);
    }

    public static String of(List<Trend> trends) {
        return trends.stream().map(Json::of).collect(Collectors.joining(",", "[", "]"));
    }
}
