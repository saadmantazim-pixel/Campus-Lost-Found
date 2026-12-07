package campuslostfound;

public final class Match {
    private final LostItem lostItem;
    private final FoundItem foundItem;
    private final double score;

    public Match(LostItem lostItem, FoundItem foundItem, double score) {
        if (lostItem == null || foundItem == null) {
            throw new IllegalArgumentException("Both reports are required");
        }
        if (score < 0.0 || score > 100.0) {
            throw new IllegalArgumentException("score must be between 0 and 100");
        }
        this.lostItem = lostItem;
        this.foundItem = foundItem;
        this.score = score;
    }

    public LostItem getLostItem() { return lostItem; }
    public FoundItem getFoundItem() { return foundItem; }
    public double getScore() { return score; }

    public String getSummary() {
        return String.format("%.0f%% match: %s | %s", score,
                lostItem.getDescription(), foundItem.getDescription());
    }
}
