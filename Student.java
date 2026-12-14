public class Student extends Member {
    private final int grade;


    public Student(int memberShipId, String name, int grade) {
        super(memberShipId, name, "Student", 3);
        if (grade > 12 || grade < 1) {
            throw new IllegalArgumentException("Grade From 1--12 ");
        }
        this.grade = grade;
    }

    @Override
    public String getExtraDetail() {
        return "Grade: " + grade;
    }

    public int getGrade() {
        return grade;
    }
}
