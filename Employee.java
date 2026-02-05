public class Employee {

    private Long id;
    private String name;
    private Double basicSalary;

    public Employee(Long id, String name, Double basicSalary) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
    }
    public double calculateHRA(){

        return basicSalary * 0.20;
    }
    public double calculateDA(){

        return basicSalary * 0.10;
    }
    public double calculateGrassSalary(){

        return basicSalary + calculateHRA()+calculateDA();
    }

    public void displayEmplayeeDetails(){

        System.out.println("Emplaye name : "+name);
        System.out.println("Emplaye ID : "+ id);
        System.out.println("Emplaye basicSalary : "+basicSalary);
      System.out.println();
        System.out.println("Employee HRA : "+calculateHRA());
        System.out.println("Employee DRA : "+calculateDA());
        System.out.println("Employee GrossSalary : "+calculateGrassSalary());

    }

}
