
package lms.model;

public abstract class Member {

    private String memberId;
    private String name;
    private int borrowedCount;
    private int maxBorrowLimit;

    public Member(String memberId, String name, int maxBorrowLimit) {
        if (memberId == null || memberId.isBlank()) {
            throw new IllegalArgumentException("Member ID cannot be blank");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be blank");
        }

        this.memberId = memberId;
        this.name = name;
        this.maxBorrowLimit = maxBorrowLimit;
        this.borrowedCount = 0;
    }

    public String getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public int getBorrowedCount() {
        return borrowedCount;
    }

    public int getMaxBorrowLimit() {
        return maxBorrowLimit;
    }

    public boolean canBorrow() {
        return borrowedCount < maxBorrowLimit;
    }

    public void borrowItem() {
        if (!canBorrow()) {
            throw new IllegalStateException("Borrowing limit reached");
        }
        borrowedCount++;
    }

    public void returnItem() {
        if (borrowedCount > 0) {
            borrowedCount--;
        }
    }

    @Override
    public String toString() {
        return "Member{memberId='" + memberId
                + "', name='" + name
                + "', borrowedCount=" + borrowedCount
                + ", maxBorrowLimit=" + maxBorrowLimit + "}";
    }
}
