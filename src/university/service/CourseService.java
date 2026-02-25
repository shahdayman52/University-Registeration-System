package university.service;

import university.model.Course;

public class CourseService {

    private Course[] courses = new Course[20];
    private int count = 0;

    public void addCourse(Course course) {
        courses[count++] = course;
    }

    public void viewCourses() {
        for (int i = 0; i < count; i++) {
            System.out.println("Course ID: " + courses[i].getCourseId()
                    + ", Name: " + courses[i].getCourseName());
        }
    }
    public Course findCourseById(int id) {

        for (int i = 0; i < count; i++) {
            if (courses[i].getCourseId() == id) {
                return courses[i];
            }
        }

        throw new RuntimeException("Course not found with ID: " + id);
    }
}