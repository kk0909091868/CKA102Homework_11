package hw1;

public class CubeTest {

    public static void main(String[] args) {

        try {

            Cube cube = new Cube(-5);

            System.out.println(
                "正立方體體積：" +
                cube.getVolume()
            );

        } catch (CubeException e) {

            System.out.println(
                e.getMessage()
            );

        }

    }

}