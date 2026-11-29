package LSM;
public abstract class Lm {
    private int memberId;
    private String memberName;

    public Lm(int id, String name) {
        memberId = id;
        memberName = name;
    }

    public int getMemberId() { return memberId; }
    public String getMemberName() { return memberName; }

    public abstract int calculateBorrowLimit();
}