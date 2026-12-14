/** Culture readiness score (0-100). Shared outcomes and collaboration are weighted highest. */
public final class Readiness {
    private Readiness() {}

    public static double score(int collaboration, int sharedMetrics, int knowledgeSharing, int newRoles) {
        double raw = collaboration * 0.30 + sharedMetrics * 0.30 + knowledgeSharing * 0.25 + newRoles * 0.15;
        return Math.round(raw / 5 * 1000) / 10.0;
    }
}
