 import java.util.Scanner;

class Student{
   int rollno;
   char grade;
   String name;
   String course;
   float marks;

   Scanner sc= new Scanner(System.in);


    void calculateGrade(){

        if(marks>=90){
            grade ='A';
        }
        else if (marks>=80){
            grade ='B';

        }
        else if( marks>=70){
            grade='C';

        }
        else if(marks>=60){
            grade='D';

        }

        else if(marks>=50){
            grade='P';

        }
        else {
            grade ='F';
        }

}
   void displaydetails(){
     System.out.println("--------------------------------");

     System.out.println("Name:"+name);
     System.out.println("Rollno:"+rollno);
     System.out.println("Marks:"+marks);
     System.out.println("Course:"+course);
     System.out.println("Grade:"+grade);

      System.out.println("--------------------------------");
   }

   void Menu(){
    System.out.println("Add your details");
   }

    public void inputdetails(){
    System.out.println("Enter name:");
    name = sc.nextLine();
    System.out.println("Enter roll number:");
    rollno = sc.nextInt(); 
    sc.nextLine();
    System.out.println("Enter course:");
    course = sc.nextLine();

    System.out.println("Enter marks:");
    marks = sc.nextFloat();

    calculateGrade();

   }

}

class StudentManagementSystem {
    Student[] students;
    int studentCount;
    Scanner sc = new Scanner(System.in);

    public void initializeSystem(int size) {
        students = new Student[size];
        studentCount = 0;
    }

    public void addStudent() {
        if (studentCount >= students.length) {
            System.out.println("Cannot add more students. Array is full!");
            return;
        }
        Student s = new Student();
        s.inputdetails();
        students[studentCount] = s;
        studentCount++;
        System.out.println("Student added successfully!\n");
    }

    public void displayAllStudents() {
        if (studentCount == 0) {
            System.out.println("No student records available!\n");
            return;
        }
        System.out.println("======= Student Records =======");
        for (int i = 0; i < studentCount; i++) {
            students[i].displaydetails();
        }
    }
}

public class Student_Record_System  {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        
         StudentManagementSystem sms = new StudentManagementSystem();

        System.out.print("Enter the maximum number of students: ");
        int size = sc.nextInt();
        sc.nextLine();
        sms.initializeSystem(size);

        int choice;
        do {
            System.out.println("\n===== Student Record Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    sms.addStudent();
                    break;
                case 2:
                    sms.displayAllStudents();
                    break;
                case 3:
                    System.out.println("Exiting the program. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 3);

        sc.close();
    }
}
          
    
    
            
    
        
            
        
    
     






    
