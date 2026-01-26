import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student[] students = new Student[10];
        int count = 0;

        while (true) {
            System.out.println("1.Add Student");
            System.out.println("2.Display Students");
            System.out.println("3.search by ID");
            System.out.println("4.Update student marks");
            System.out.println("5.Delete Student");
            System.out.println("6.Exit");
            System.out.println("Enter your Choice");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    if (count < students.length) {

                        System.out.println("Enter Student Id :");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Enter Student Name :");
                        String name = sc.nextLine();
                        System.out.println("Enter Student Marks :");
                        int marks = sc.nextInt();

                        students[count] = new Student(id, name, marks);
                        count++;
                        System.out.println("Student added successfully...");
                    } else {
                        System.out.println("Students list is full..");
                    }
                    break;

                case 2:
                    if (count == 0) {
                        System.out.println("No students to display");
                    } else {
                        for (int i = 0; i < count; i++) {
                            students[i].display();
                        }
                    }
                    break;
                case 3:
                    System.out.println("Student Id:");
                    int std_id = sc.nextInt();
                    boolean found = false;
                    if (count > 0) {
                        for (int i = 0; i < count; i++) {
                            if (students[i].getStudentId() == std_id) {
                                students[i].display();
                                found = true;
                                break;
                            }
                        }
                    }
                    if (!found) {
                        System.out.println("Student not found...");
                    }
                    break;
                case 4:
                    System.out.println("Enter student Id to change marks :");
                    int updateId  = sc.nextInt();
//                    System.out.println("Enter marks of the student :");
//                    int newMarks = sc.nextInt();
                    boolean updated = false;
                    for (int i = 0; i < count; i++) {
                        if (updateId == students[i].getStudentId()) {
                            System.out.println("Enter marks of the student :");
                            int newMarks = sc.nextInt();
                            students[i].setStudentMarks(newMarks);
                            updated = true;
                            System.out.println("Marks updated successfully!");
                            break;
                        }

                    }
                    if (!updated) {
                        System.out.println("Student not found...");
                    }
                    break;
                case 5:
                    System.out.print("Enter student ID to delete: ");
                    int deleteId = sc.nextInt();
                    int deleteIndex = -1;

                    for(int i = 0; i < count; i++){
                        if(students[i].getStudentId() == deleteId){
                            deleteIndex = i;
                            break;
                        }
                    }
                    if(deleteIndex != -1){
                        for(int i = deleteIndex; i < count - 1; i++){
                            students[i] = students[i + 1];
                        }

                        students[count - 1] = null;
                        count--;

                        System.out.println("Student deleted successfully!");
                    }
                    else{
                        System.out.println("Student not found...");
                    }
                    break;

                case 6:
                    System.out.println("Exiting...");
                    return;
            }
        }
    }
}