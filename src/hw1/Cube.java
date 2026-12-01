package hw1;

public class Cube {

    private double length;

    public Cube() {

        this.length = 1;

    }

    public Cube(double length)
        throws CubeException {

        setLength(length);

    }

    public void setLength(double length)
        throws CubeException {

        if (length <= 0) {

            throw new CubeException(
                "正立方體邊長不得為0或是負數"
            );

        }

        this.length = length;

    }

    public double getLength() {

        return length;

    }

    public double getVolume() {

        return length * length * length;

    }

}