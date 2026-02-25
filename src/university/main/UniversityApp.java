package university.main;
import university.model.*;
import university.service.*;
import university.exception.*;


import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
public class UniversityApp {
    public static void main(String[] args) {
        StudentService studentService = new StudentService();
    CourseService courseService = new CourseService();
    RegistrationService registrationService = new RegistrationService();
    Scanner scanner = new Scanner(System.in);

    boolean running = true;

           while (running) {
        System.out.println("\n--- University System Menu ---");
        System.out.println("1. Add Student");
        System.out.println("2. View Students");
        System.out.println("3. Add Course");
        System.out.println("4. Search Student by ID");
        System.out.println("5. Register student to course");
        System.out.println("6. Assign grade");
        System.out.println("7. View registrations");
               System.out.println("8. Calculate student's average grade");
               System.out.println("9. View courses registered by student");
        System.out.println("10. Save Report to File");
        System.out.println("0. Exit");
        System.out.print("Choose: ");

        int choice = scanner.nextInt();

               switch (choice) {
                   case 1:
                       System.out.print("Enter student ID: ");
                       int id = scanner.nextInt();
                       scanner.nextLine(); // clear buffer

                       System.out.print("Enter student name: ");
                       String name = scanner.nextLine();

                       studentService.addStudent(new Student(id, name));
                       System.out.println("Student added.");
                       break;
                   case 2:
                       studentService.viewStudents();
                       break;
                   case 3:
                       System.out.print("Enter course ID: ");
                       int cid = scanner.nextInt();
                       scanner.nextLine();

                       System.out.print("Enter course name: ");
                       String cname = scanner.nextLine();

                       courseService.addCourse(new Course(cid, cname));
                       System.out.println("Course added.");
                       break;
                   case 4:
                       System.out.print("Enter student ID: ");
                       int searchId = scanner.nextInt();

                       try {
                           Student s = studentService.searchStudentById(searchId);
                           System.out.println("Found: " + s.getName());
                       } catch (StudentNotFoundException e) {
                           System.out.println(e.getMessage());
                       }
                       break;
                   case 5:
                       System.out.print("Student ID: ");
                       int sid = scanner.nextInt();

                       System.out.print("Course ID: ");
                       int c_id = scanner.nextInt();

                       try {
                           Student st = studentService.searchStudentById(sid);
                           Course cr = courseService.findCourseById(c_id); // we add this next
                           registrationService.register(st, cr);
                           System.out.println("Student registered to course.");
                       } catch (Exception e) {
                           System.out.println(e.getMessage());
                       }
                       break;
                   case 6:
                       System.out.print("Student ID: ");
                       int sId = scanner.nextInt();

                       System.out.print("Course ID: ");
                       int cId = scanner.nextInt();

                       System.out.print("Grade: ");
                       double grade = scanner.nextDouble();

                       try {
                           Student st = studentService.searchStudentById(sId);
                           Course cr = courseService.findCourseById(cId);
                           registrationService.assignGrade(st, cr, grade);
                           System.out.println("Grade assigned.");
                       } catch (Exception e) {
                           System.out.println(e.getMessage());
                       }
                       break;
                   case 7:
                       registrationService.viewRegistrations();
                       break;
                   case 8:
                       System.out.print("Enter student ID: ");
                       int avgId = scanner.nextInt();
                       try {
                           Student st = studentService.searchStudentById(avgId);
                           double avg = registrationService.calculateAverage(st);
                           System.out.println(st.getName() + "'s average grade: " + avg);
                       } catch (StudentNotFoundException e) {
                           System.out.println(e.getMessage());
                       }
                       break;
                   case 9:
                       System.out.print("Enter student ID: ");
                       int coursesId = scanner.nextInt();
                       try {
                           Student st = studentService.searchStudentById(coursesId);
                           System.out.println("Courses registered by " + st.getName() + ":");
                           for (int i = 0; i < registrationService.getCount(); i++) {
                               Registration r = registrationService.getRegistrationAt(i);
                               if (r.getStudent() == st) {
                                   System.out.println("- " + r.getCourse().getCourseName() + " | Grade: " + r.getGrade());
                               }
                           }
                       } catch (StudentNotFoundException e) {
                           System.out.println(e.getMessage());
                       }
                       break;
                   case 10:
                       try (FileWriter writer = new FileWriter("report.txt")) {
                           Student[] allStudents = studentService.getStudents(); // We'll add this getter
                           int studentCount = studentService.getCount();         // We'll add this getter

                           for (int i = 0; i < studentCount; i++) {
                               Student s = allStudents[i];
                               writer.write("Student: " + s.getName() + " (ID: " + s.getId() + ")\n");

                               for (int j = 0; j < registrationService.getCount(); j++) {
                                   Registration r = registrationService.getRegistrationAt(j);
                                   if (r.getStudent() == s) {
                                       writer.write("  Course: " + r.getCourse().getCourseName() +
                                               " | Grade: " + r.getGrade() +
                                               " | Status: " + r.getStatus() + "\n");
                                   }
                               }

                               double avg = registrationService.calculateAverage(s);
                               writer.write("Average: " + avg + "\n\n");
                           }

                           System.out.println("Report saved to report.txt");

                       } catch (IOException e) {
                           System.out.println("Error writing file");
                       }
                       break;
                   case 0:
                       running = false;
                       break;
                   default:
                       System.out.println("Invalid choice");
               }

           }
        scanner.close();
}
}
