//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        InventoryManager inventory = new InventoryManager();
        BorrowingService borrowingService = new BorrowingService();

        inventory.addItem(new PhysicalBook("Harry Potter"));
        inventory.addItem(new EBook("Lord of the Rings"));

        User user1 = new User("John", true);

        Borrowable targetBook = inventory.findItemByTitle("Harry Potter");
        Borrowable targetBook2 = inventory.findItemByTitle("Lord of the Rings");

        borrowingService.checkoutItem(targetBook, user1);
        borrowingService.checkoutItem(targetBook2, user1);

        borrowingService.checkoutItem(targetBook, new User("Alice", true));
        borrowingService.checkoutItem(targetBook2, new User("Alice", true));

        borrowingService.returnItem(targetBook);
        borrowingService.checkoutItem(targetBook, new User("Alice", true));
    }
}