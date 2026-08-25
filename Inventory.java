import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class Inventory {
   Map<Integer,Hardware> inventory = new HashMap<>();

    public void addItem(Hardware item) {
        inventory.put(item.getpartID(), item);
    }

    public void removeItem(Hardware item) {
        inventory.remove(item.getpartID(),item);
    }

    public void adjustQuantity(int partID, int amount) {
        Hardware item = inventory.get(partID);

        if(item == null) {
            throw new IllegalArgumentException("This part ID doesn't exist.");
        }

        int newQuantity = item.getStockQuantity() + amount;

        if(newQuantity < 0) {
            throw new IllegalArgumentException("The quantity can't be  0.");
        }
    }

    public Optional<Hardware> findİtem(int partID) {
        return Optional.ofNullable(inventory.get(partID));
    }

    public List<Hardware> getInventorySorted(Comparator<Hardware> comparator) {
        List<Hardware> items = new ArrayList<>(inventory.values());
        items.sort(comparator);
        return items;
    }


    public List<Hardware> getLowStockItems(int threshold) {
        List<Hardware> lowStockItems = new ArrayList<>();

        for(Hardware item : inventory.values()) {
            if(item.getStockQuantity() < threshold) {
                lowStockItems.add(item);
            }
        }
        return lowStockItems;
    }
}
