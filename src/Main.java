import java.util.Scanner;

public class Main {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        while(true){

            System.out.println("\n1 Add Student");
            System.out.println("2 View by Dept");
            System.out.println("3 Add Course");
            System.out.println("4 Enroll");
            System.out.println("5 Exit");

            int ch=sc.nextInt();

            try{

                switch(ch){

                    case 1:
                        System.out.print("ID:");
                        int id=sc.nextInt();
                        System.out.print("Name:");
                        String name=sc.next();
                        System.out.print("Age:");
                        int age=sc.nextInt();
                        System.out.print("Dept:");
                        String dept=sc.next();

                        StudentDAO.insertStudent(
                                new Student(id,name,age,dept));
                        break;

                    case 2:
                        System.out.print("Dept:");
                        StudentDAO.filterByDepartment(sc.next());
                        break;

                    case 3:
                        System.out.print("ID:");
                        int cid=sc.nextInt();
                        System.out.print("Name:");
                        String cname=sc.next();
                        System.out.print("Credits:");
                        int cr=sc.nextInt();

                        CourseDAO.insertCourse(
                                new Course(cid,cname,cr));
                        break;

                    case 4:
                        System.out.print("Student ID:");
                        int sid=sc.nextInt();
                        System.out.print("Course ID:");
                        int co=sc.nextInt();

                        EnrollmentDAO.enroll(sid,co);
                        break;

                    case 5:
                        System.out.println("Goodbye");
                        return;
                }

            }catch(Exception e){
                System.out.println("Error: "+e.getMessage());
            }
        }
    }
}