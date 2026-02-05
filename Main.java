import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the name of Student...:");
        String studentName=sc.nextLine();
        System.out.println("enter the Roll number of Student...:");
        int rollNumber= sc.nextInt();

        int studentMarks[]=new int[5];

        System.out.println("Enter the 5 subject marks of Student... ");

        for(int i=0;i<studentMarks.length;i++){
            int sub=i+1;
          System.out.println("Enter subject "+sub+" : ");
          studentMarks[i] =sc.nextInt();

        }
        GetStudentResult(studentName,rollNumber,studentMarks);
    }
    public static void GetStudentResult(String name,int rollNum,int[] marks){
      int totalMarks=0;
      boolean statusFail=false;
      for(int i=0;i< marks.length;i++){
          totalMarks=totalMarks+marks[i];
          if(marks[i]<35){
          statusFail=true;
          }
      }

      double averageMarks=totalMarks/5.0;
      String sResult= statusFail ? "Fail" :"PASS";
  System.out.println("==================================================================================");
        System.out.println("Name          : "+name);
        System.out.println("RollNumber    : "+rollNum);
        System.out.println("Total Marks   : "+totalMarks);
        System.out.println("Average Marks : "+averageMarks);
        System.out.println("Result        : "+sResult);
    }
}