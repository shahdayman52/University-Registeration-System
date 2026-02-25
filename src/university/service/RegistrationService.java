package university.service;

import university.model.*;

public class RegistrationService implements Gradable{

    private Registration[] registrations = new Registration[100];
    private int count = 0;

    // Register student to course
    public void register(Student student, Course course) {
        registrations[count++] = new Registration(student, course);
    }

    // Assign grade for a student in a course
    public void assignGrade(Student student, Course course, double grade) {
        for (int i = 0; i < count; i++) {
            Registration r = registrations[i];
            if (r.getStudent() == student && r.getCourse() == course) {
                r.assignGrade(grade);
                return;
            }
        }
        System.out.println("Registration not found.");
    }

    public void viewRegistrations() {
        for (int i = 0; i < count; i++) {
            Registration r = registrations[i];
            System.out.println(
                    r.getStudent().getName() +
                            " → " + r.getCourse().getCourseName() +
                            " | Grade: " + r.getGrade() +
                            " | Status: " + r.getStatus()
            );
        }
    }
//calculateStudentAverage
 @Override
 public double calculateAverage(Student student) {
        double sum = 0;
        int countGrades = 0;

        for (int i = 0; i < count; i++) {
            Registration r = registrations[i];
            if (r.getStudent() == student && r.getGrade() >= 0) {
                sum += r.getGrade();
                countGrades++;
            }
        }

        return countGrades == 0 ? 0 : sum / countGrades;
    }
    public int getCount() {
        return count;
    }

    public Registration getRegistrationAt(int index) {
        if (index >= 0 && index < count) {
            return registrations[index];
        }
        return null;
    }

}