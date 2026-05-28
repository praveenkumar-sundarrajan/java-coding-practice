import java.util.*;

public class Main {
    public static void main(String[] args) {
        
        // 1️⃣ Creating Map
        Map<String, Integer> map = new HashMap<>();
        
        // 2️⃣ put()
        map.put("Apple", 10);
        map.put("Banana", 20);
        map.put("Mango", 15);
        
        System.out.println("Original Map: " + map);
        
        // 3️⃣ get()
        System.out.println("Value of Apple: " + map.get("Apple"));
        
        // 4️⃣ containsKey()
        System.out.println("Contains Banana? " + map.containsKey("Banana"));
        
        // 5️⃣ containsValue()
        System.out.println("Contains value 15? " + map.containsValue(15));
        
        // 6️⃣ keySet()
        System.out.println("All Keys: " + map.keySet());
        
        // 7️⃣ values()
        System.out.println("All Values: " + map.values());
        
        // 8️⃣ entrySet() + getKey() + getValue()
        System.out.println("Using entrySet:");
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println("Key: " + entry.getKey() +
                               ", Value: " + entry.getValue());
        }
        
        // 9️⃣ remove()
        map.remove("Banana");
        System.out.println("After Removing Banana: " + map);
        
        // 🔟 size()
        System.out.println("Size: " + map.size());
        
        // 1️⃣1️⃣ isEmpty()
        System.out.println("Is Empty? " + map.isEmpty());
        
        // 1️⃣2️⃣ clear()
        map.clear();
        System.out.println("After clear(): " + map);
    }
}