/** An insight attached to a trend: either a statistic or a recommended action. */
public sealed interface Insight permits Insight.Stat, Insight.Action {
    record Stat(String label, int percent) implements Insight {}
    record Action(String text) implements Insight {}
}
