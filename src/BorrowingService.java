public class BorrowingService {
    public void checkoutItem(Borrowable item, User user){
        if(item == null){
            System.out.println("Error: Item does not exist in inventory");
            return;
        }
        if (item.isAvailable()){
            item.setAvailable(false);
            if (item instanceof AbstractBook){
                String type = ((AbstractBook) item).getBookType();
                System.out.println("Success: " + user.getName() + " checked out the " + type + " '" + item.getTitle() + "'");
            } else {
                System.out.println("Success: " + user.getName() + " checked out '" + item.getTitle() + "'");
            }
        } else {
            System.out.println("Sorry, '" + item.getTitle() + "' is currently checked out.");
        }
    }

    public void returnItem(Borrowable item){
        if (item != null && !item.isAvailable()){
            item.setAvailable(true);
            System.out.println("Returned: " + item.getTitle() + " is now available");
        }
    }
}
