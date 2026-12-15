public interface Borrowable {
    boolean issueTo(String memberId);

    void returnItem();

    boolean isAvailable();
}
