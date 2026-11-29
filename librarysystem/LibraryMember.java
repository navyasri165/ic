public abstract class LibraryMember {

    private int memberId;
    private String memberName;

    // Constructor
    public LibraryMember(int memberId, String memberName) {

        this.memberId = memberId;
        this.memberName = memberName;
    }

    // Getters
    public int getMemberId() {
        return memberId;
    }

    public String getMemberName() {
        return memberName;
    }

    // Abstract method
    public abstract int calculateBorrowLimit();

    public abstract String getMemberType();
}