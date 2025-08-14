package hazem;

import java.util.ArrayList;
import java.util.Collection;

public class main {

    public static void main(String[] args) {
        Collection<String> collection = new ArrayList<>();

        // إضافة عناصر
        collection.add("Apple");
        collection.add("Banana");
        collection.add("Cherry");

        // التحقق من وجود عنصر
        System.out.println("Contains Apple? " + collection.contains("Apple")); // true

        // طباعة الحجم
        System.out.println("Size: " + collection.size()); // 3

        // إزالة عنصر
        collection.remove("Banana");
        System.out.println("After removal: " + collection);

        // تحويل إلى مصفوفة
        Object[] array = collection.toArray();
        for (Object fruit : array) {
            System.out.println(fruit);
        }

        // مسح المجموعة
        collection.clear();
        System.out.println("Is collection empty? " + collection.isEmpty()); // true
    }
}
