package university.service;

import university.model.Student;
import university.exception.StudentNotFoundException;

public class StudentService {
    private Student[] students= new Student[50];
    private int count;

    //add-student
    public void addStudent(Student student){
        students[count++]= student;
    }

    // View all students
    public void viewStudents() {
        for (int i = 0; i < count; i++) {
            System.out.println("ID: " + students[i].getId()
                    + ", Name: " + students[i].getName());
        }
    }
    // Search student by ID (recur.)
    public Student searchStudentById(int id) throws StudentNotFoundException {
        return searchRecursive(id, 0);
    }
    private Student searchRecursive(int id, int index) throws StudentNotFoundException {
        if (index == count) {
            throw new StudentNotFoundException("Student not found with ID: " + id);
        }
        if (students[index].getId() == id) {
            return students[index];
        }
        return searchRecursive(id, index + 1);
    }

    public Student[] getStudents() {
        return students;
    }

    public int getCount() {
        return count;
    }
}
