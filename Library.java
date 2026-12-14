public class Library {
    private final LibraryItem[] items = new LibraryItem[10];
    private final Member[] members = new Member[10];
    private int itemCount = 0;
    private int memberCount = 0;


    public boolean addItem(LibraryItem item) {
        if (item == null) {
            System.out.println("Cannot Add .item is Missing ");
            return false;
        }
        if (itemCount == items.length) {
            System.out.println("Cannot Add item . Items Is Full");
            return false;
        }
        if (findItem(item.getCatalogueID()) != null) {
            System.out.println("Cannot add : item id is Already in Items");
            return false;
        }
        items[itemCount] = item;
        itemCount++;
        return true;
    }

    public LibraryItem findItem(int id) {
        for (int i = 0; i < itemCount; i++) {
            if (items[i].getCatalogueID() == id) {
                return items[i];
            }
        }
        return null;
    }

    public boolean registerMember(Member member) {
        if (member == null) {
            System.out.println("Cannot Register: its null");
            return false;
        }
        if (memberCount == members.length) {
            System.out.println("Cannot Register. Register Is Full");
            return false;
        }
        if (findMember(member.getMemberShipId()) != null) {
            System.out.println("Cannot add : member id is Already in member");
            return false;
        }
        members[memberCount] = member;
        memberCount++;
        return true;
    }

    public Member findMember(int id) {
        for (int i = 0; i < memberCount; i++) {
            if (members[i].getMemberShipId() == id) {
                return members[i];
            }
        }
        return null;
    }

    public boolean borrowItem(int memberID, int itemId) {
        Member member = findMember(memberID);
        if (member == null) {
            System.out.println("Cannot Borrow member not found");
            return false;
        }
        LibraryItem item = findItem(itemId);
        if (item == null) {
            System.out.println("Cannot Borrow Item not found");
            return false;
        }
        if (!item.isAvailable()) {
            System.out.println("Item not Available ");
            return false;
        }
        if (!member.canBorrow()) {
            System.out.println(" Cannot borrow you reached the max borrow limit");
            return false;
        }
        item.borrowBy(memberID);
        member.addBorrowed();
        return true;
    }

    public double returnItem(int memberId, int itemId, int daysLate) {
        Member member = findMember(memberId);
        if (member == null) {
            System.out.println("Cannot Register: member not found");
            return -1;
        }
        LibraryItem item = findItem(itemId);
        if (item == null) {
            System.out.println("Cannot Borrow Item not found");
            return -1;
        }
        if (daysLate < 0) {
            System.out.println("Late days cannot negative numbers");
            return -1;
        }
        if (item.isAvailable()) {
            System.out.println("item not borrow by anyone");
            return -1;
        }
        if (item.getBorrowerId() != memberId) {
            System.out.println("this item held by member");
            return -1;
        }
        double fee = item.calculateLateFee(daysLate);
        item.returnBy(memberId);
        member.removeBorrowed();
        return fee;
    }

    public void displayMembers() {
        if (memberCount == 0) {
            System.out.println("No Members Register");
            return;
        }
        for (int i = 0; i < memberCount; i++) {
            System.out.println(members[i].getSummary());
        }
    }

    public void displayItems() {
        if (itemCount == 0) {
            System.out.println("no item in library to display");
            return;
        }
        for (int i = 0; i < itemCount; i++) {
            System.out.println(items[i].getSummary());
        }
    }

}
