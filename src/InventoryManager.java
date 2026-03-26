import java.util.ArrayList;
import java.util.List;

public class InventoryManager {
    private final List<Borrowable> items = new ArrayList<>();

    public void addItem(Borrowable item){
        items.add(item);
    }

    public Borrowable findItemByTitle(String title){
        for (Borrowable item : items){
            if (item.getTitle().equalsIgnoreCase(title)){
                return item;
            }
        }
        return null;
    }
}
