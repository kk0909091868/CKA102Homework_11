package hw1;

class Hero {

    public void move() {

        System.out.println("角色正在移動");

    }

    public void defend() {

        System.out.println("角色正在防禦");

    }
}

class Warrior extends Hero {

}

class Mage extends Hero {

}

public class HeroDemo {
	 public static void main(String[] args) {

	        Warrior warrior = new Warrior();

	        Mage mage = new Mage();

	        warrior.move();

	        warrior.defend();

	        mage.move();

	        mage.defend();

	    }
}
