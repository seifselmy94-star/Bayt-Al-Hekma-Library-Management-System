public class Member {
    private final int memberShipId;
    private final String name;
    private final String typeName;
    private final int borrowLimit;
    private int heldNumber;

   public Member(int memberShipId, String name, String typeName, int borrowLimit) {
        if (memberShipId <= 0) {
            throw new IllegalArgumentException("Member Ship Id must be positive number");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cant be Blank or null");
        }
        this.memberShipId = memberShipId;
        this.name = name;
        this.typeName = typeName;
        this.borrowLimit = borrowLimit;
        this.heldNumber = 0;
    }

    public boolean canBorrow() {
        return heldNumber < borrowLimit;
    }

    public void addBorrowed() {
        heldNumber++;
    }

    public void removeBorrowed() {
        if (heldNumber > 0)
            heldNumber--;
    }

    public String getSummary() {
        return "ID: " + memberShipId + " --- " + name + " --- " + getExtraDetail() + " --- " + "Held Number: " + heldNumber + " --- " + borrowLimit + " borrowLimit";
    }

    public String getExtraDetail() {
        return "";
    }

    public int getMemberShipId() {
        return memberShipId;
    }

    public String getName() {
        return name;
    }

    public String getTypeName() {
        return typeName;
    }

    public int getBorrowLimit() {
        return borrowLimit;
    }

    public int getHeldNumber() {
        return heldNumber;
    }
}
