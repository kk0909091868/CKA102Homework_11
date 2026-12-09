package hw8;


import java.util.ArrayList;
import java.util.Iterator;
import java.math.BigInteger;

public class Homework8 {

    public static void main(String[] args) {

        // 1. 建立 Collection 集合物件
        ArrayList<Object> collection = new ArrayList<>();

        // 2. 加入題目指定的十筆資料
        collection.add(Integer.valueOf(100));
        collection.add(Double.valueOf(3.14));
        collection.add(Long.valueOf(21L));
        collection.add(Short.valueOf("100"));
        collection.add(Double.valueOf(5.1));
        collection.add("Kitty");
        collection.add(Integer.valueOf(100));
        collection.add(new Object());
        collection.add("Snoopy");
        collection.add(new BigInteger("1000"));

        // 3. 使用 Iterator 印出所有元素
        System.out.println("===== Iterator =====");

        Iterator<Object> iterator = collection.iterator();

        while (iterator.hasNext()) {
            Object value = iterator.next();
            System.out.println(value);
        }

        // 4. 使用傳統 for 迴圈印出所有元素
        System.out.println("===== 傳統 for =====");

        for (int i = 0; i < collection.size(); i++) {

            System.out.println(collection.get(i));

        }

        // 5. 使用 foreach 迴圈印出所有元素
        System.out.println("===== foreach =====");

        for (Object value : collection) {

            System.out.println(value);

        }

        // 6. 移除不是 Number 相關的物件
        System.out.println("===== 移除非 Number 物件 =====");

        Iterator<Object> removeIterator = collection.iterator();

        while (removeIterator.hasNext()) {

            Object value = removeIterator.next();

            if (!(value instanceof Number)) {

                removeIterator.remove();

            }

        }

        // 7. 再次印出移除後的所有元素
        System.out.println("===== 移除後的集合 =====");

        for (Object value : collection) {

            System.out.println(value);

        }

    }

}
