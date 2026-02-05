import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        List<Employee> list=new ArrayList<>();
        list.add(new Employee(101L,"Bhaskar",30000.0));
        list.add(new Employee(102L,"Chandra",28000.0));
        list.add(new Employee(103L,"Sai",27000.0));
        list.add(new Employee(104L,"Harsha",26000.0));
        System.out.println();

        System.out.println("Employee Payroll details are shown below...");
        System.out.println("================================================");
        for(Employee emp: list){
            emp.displayEmplayeeDetails();
            System.out.println("================================================");
        }
    }
}