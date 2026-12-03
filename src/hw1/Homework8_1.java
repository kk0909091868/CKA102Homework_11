package hw1;

import java.util.ArrayList;
import java.util.Iterator;
import java.math.BigInteger;

public class Homework8_1 {

    public static void main(String[] args) {

        ArrayList<Object> list =
            new ArrayList<Object>();

        list.add(Integer.valueOf(100));

        list.add(Double.valueOf(3.14));

        list.add(Long.valueOf(21L));

        list.add(Short.valueOf("100"));

        list.add(Double.valueOf(5.1));

        list.add("Kitty");

        list.add(Integer.valueOf(100));

        list.add(new Object());

        list.add("Snoopy");

        list.add(new BigInteger("1000"));


        // 第一種：使用 Iterator 印出所有元素

        System.out.println("使用 Iterator：");

        Iterator<Object> iterator =
            list.iterator();

        while (iterator.hasNext()) {

            Object obj =
                iterator.next();

            System.out.println(obj);

        }


        // 第二種：使用傳統 for 迴圈

        System.out.println("使用傳統 for：");

        for (int i = 0; i < list.size(); i++) {

            System.out.println(
                list.get(i)
            );

        }


        // 第三種：使用 foreach

        System.out.println("使用 foreach：");

        for (Object obj : list) {

            System.out.println(obj);

        }


        // 移除不是 Number 型別的物件

        Iterator<Object> removeIterator =
            list.iterator();

        while (removeIterator.hasNext()) {

            Object obj =
                removeIterator.next();

            if (!(obj instanceof Number)) {

                removeIterator.remove();

            }

        }


        // 印出移除後的集合

        System.out.println("移除後的結果：");

        for (Object obj : list) {

            System.out.println(obj);

        }

    }

}