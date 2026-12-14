public abstract class LibraryItem {
    private final int catalogueID;
    private final String title;
    private final String typeName;
    private final double dailyLateFee;
    int borrowerId;

    public LibraryItem(int catalogueID, String title, String typeName, double dailyLateFee) {

        if (catalogueID < 0) {
            throw new IllegalArgumentException("inter positive number");
        }
        this.catalogueID = catalogueID;
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title must not Blank");
        }
        this.title = title;
        this.typeName = typeName;
        this.dailyLateFee = dailyLateFee;
        this.borrowerId = 0;
    }

    public boolean isAvailable() {
        if (borrowerId == 0) {
            return true;
        }
        return false;
    }

    public boolean borrowBy(int memberId) {
        if (memberId <= 0 || !isAvailable()) {
            return false;
        }
        borrowerId = memberId;
        return true;
    }

    public boolean returnBy(int memberId) {
        if (borrowerId != memberId || isAvailable()) {
            return false;
        }
        borrowerId = 0;
        return true;
    }

    public double calculateLateFee(int DaysLate) {
        if (DaysLate < 0) {
            throw new IllegalArgumentException("Invalid Late Days must positive number");
        }
        return dailyLateFee * DaysLate;
    }

    public String getSummary() {
        String status;
        if (isAvailable()) {
            status = "isAvailable";
        } else {
            status = "borrowBy :" + borrowerId;
        }
        return typeName + " --- " + "ID:" + catalogueID + " --- " + title + " --- " + getExtraDetail() + " --- " + status;
    }

    public abstract String getExtraDetail();

    public int getCatalogueID() {
        return catalogueID;
    }

    public String getTitle() {
        return title;
    }

    public String getTypeName() {
        return typeName;
    }

    public double getDailyLateFee() {
        return dailyLateFee;
    }

    public int getBorrowerId() {
        return borrowerId;
    }
}
