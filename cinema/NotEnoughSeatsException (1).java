public class NotEnoughSeatsException extends Exception {
    private final String showName;
    private final int requested;
    private final int remaining;

    public NotEnoughSeatsException(String showName, int requested, int remaining) {
        super("Yeterli koltuk yok!");
        this.showName = showName;
        this.requested = requested;
        this.remaining = remaining;
    }

    public String getShowName() { return showName; }
    public int getRequested() { return requested; }
    public int getRemaining() { return remaining; }

    public int getMaxPurchasable() {
        return remaining;
    }

    @Override
    public String getMessage() {
        return super.getMessage()
                + " [Film: " + showName
                + ", İstenen: " + requested
                + ", Kalan: " + remaining
                + ", En fazla: " + getMaxPurchasable() + "]";
    }
}