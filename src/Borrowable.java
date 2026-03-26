public interface Borrowable {
    String getTitle();
    boolean isAvailable();
    void setAvailable(boolean available);
}
