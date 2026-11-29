package LSM;
public class FacultyMember extends Lm {

    public FacultyMember(int id, String name) {
        super(id, name);
    }

    @Override
    public int calculateBorrowLimit() {
        return 5;
    }
}
