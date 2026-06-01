import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagementSystem{

    public static void main(String[] args){

        Scanner sc=new Scanner(System.in);
        ArrayList<Student> students=new ArrayList<>();

        while (true){

            System.out.println("\n****** STUDENT RECORD MANAGEMENT SYSTEM ******");
            System.out.println("1] Add Student");
            System.out.println("2] View Students");
            System.out.println("3] Update Student");
            System.out.println("4] Delete Student");
            System.out.println("5] Exit");

            System.out.print("Enter your choice: ");
            int choice=sc.nextInt();

            switch(choice){

                case 1:
                    System.out.print("Enter Student ID: ");
                    int id=sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name=sc.nextLine();

                    System.out.print("Enter Marks: ");
                    double marks=sc.nextDouble();

                    students.add(new Student(id,name,marks));

                    System.out.println("Student Added Successfully!");
                    break;

                case 2:
                    if(students.isEmpty()){
                        System.out.println("No Records Found.");
                    }else{
                        for(Student student : students){
                            System.out.println(student);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Student ID to Update: ");
                    int updateId=sc.nextInt();
                    sc.nextLine();

                    boolean updated=false;

                    for (Student student : students) {

                        if (student.getId()==updateId) {

                            System.out.print("Enter New Name: ");
                            String newName=sc.nextLine();

                            System.out.print("Enter New Marks: ");
                            double newMarks=sc.nextDouble();

                            student.setName(newName);
                            student.setMarks(newMarks);

                            System.out.println("Record Updated Successfully!");
                            updated=true;
                            break;
                        }
                    }

                    if (!updated) {
                        System.out.println("Student Not Found.");
                    }

                    break;

                case 4:
                    System.out.print("Enter Student ID to Delete: ");
                    int deleteId=sc.nextInt();

                    boolean deleted = students.removeIf(student->student.getId()==deleteId);

                    if(deleted){
                        System.out.println("Record Deleted Successfully!");
                    }else{
                        System.out.println("Student Not Found.");
                    }

                    break;

                case 5:
                    System.out.println("Program Closed.");
                    return;

                default:
                    System.out.println("Invalid Choice.");
            }
        }
    }
}