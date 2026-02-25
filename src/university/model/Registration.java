package university.model;

import java.time.LocalDate;

public class Registration {

    private Student student;
    private Course course;
    private double grade;
    private LocalDate registrationDate;

    public Registration(Student student, Course course) {
        this.student = student;
        this.course = course;
        this.registrationDate = LocalDate.now();
        this.grade = -1; // not graded yet

    }
    public void assignGrade(double grade) {
        this.grade = grade;
    }

    public double getGrade() {
        return grade;
    }

    public GradeStatus getStatus() {
        return grade >= 50 ? GradeStatus.PASS : GradeStatus.FAIL;
    }

    public Student getStudent() {
        return student;
    }

    public Course getCourse() {
        return course;
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }
}