public class Magazine extends LibraryItem {

    private final int issueNumber;

    public Magazine(int catalogueID, String title, int issueNumber) {
        super(catalogueID, title, "Magazine", 0.25);
        if (issueNumber <= 0) {
            throw new IllegalArgumentException("issue Number must be greater than 0");
        }
        this.issueNumber = issueNumber;
    }


    @Override
    public String getExtraDetail() {
        return "issueNumber: " + issueNumber;
    }

    public int getIssueNumber() {
        return issueNumber;
    }
}
