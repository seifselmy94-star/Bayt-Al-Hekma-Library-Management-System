public class DVD extends LibraryItem {
    private final int durationMinutes;

    public DVD(int catalogueID, String title, int durationMinutes) {
        super(catalogueID, title, "DVD", 1.00);
        if (durationMinutes <= 0) {
            throw new IllegalArgumentException("duration Minutes must be greater than 0");
        }
        this.durationMinutes = durationMinutes;
    }


    @Override
    public String getExtraDetail() {
        return "Duration Minutes: " + durationMinutes;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }
}
