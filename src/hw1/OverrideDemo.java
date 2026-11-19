package hw1;
class EmployeeBasic {

    public double getSalary() {

        return 0;
    }
}

class PartTimeBasic extends EmployeeBasic {

    private double hourlyPay = 200.0;

    private int workHour = 80;

    @Override
    public double getSalary() {

        return hourlyPay * workHour;
    }
}

public class OverrideDemo {
	  public static void main(String[] args) {

	        EmployeeBasic employee = new EmployeeBasic();

	        PartTimeBasic partTime = new PartTimeBasic();

	        System.out.println(employee.getSalary());

	        System.out.println(partTime.getSalary());
	    }
}
