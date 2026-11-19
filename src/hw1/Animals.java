package hw1;


class AnimalBase {

    private int age;

    private float weight;

    public AnimalBase(int age, float weight) {

        this.age = age;

        this.weight = weight;
    }

    public int getAge() {

        return age;
    }

    public float getWeight() {

        return weight;
    }

    public void speak() {

        System.out.println("動物年齡：" + age);

        System.out.println("動物體重：" + weight + " 公斤");
    }
}

class ElephantAnimal extends AnimalBase {

    private String name;

    public ElephantAnimal(
            int age,
            float weight,
            String name
    ) {

        super(age, weight);

        this.name = name;
    }

    @Override
    public void speak() {

        System.out.println("大象名字：" + name);

        System.out.println("大象年齡：" + getAge());

        System.out.println(
                "大象體重：" + getWeight() + " 公斤"
        );
    }
}

public class Animals{

    public static void main(String[] args) {

        AnimalBase animal = new AnimalBase(3, 8.0f);

        ElephantAnimal elephant =
                new ElephantAnimal(8, 1200.0f, "大象");

        System.out.println("=== Animal 資料 ===");

        animal.speak();

        System.out.println();

        System.out.println("=== Elephant 資料 ===");

        elephant.speak();
    }
}
