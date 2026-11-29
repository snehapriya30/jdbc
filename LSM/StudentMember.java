package LSM;
public class StudentMember extends Lm {

    public StudentMember(int id, String name) {
        super(id, name);
    }

    @Override
    public int calculateBorrowLimit() {
        return 3;
    }
}
