public class Teacher extends Member {
    private final String department;

   public Teacher(int memberShipId, String name, String department) {
        super(memberShipId, name, "Teacher", 5);
        if (department == null || department.isBlank()) {
            throw new IllegalArgumentException("Department must not blank or null");
        }
        this.department = department;
    }

    @Override
    public String getExtraDetail() {
        return "Department: " + department;
    }

    public String getDepartment() {
        return department;
    }
}
