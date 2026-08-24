package com.example.coursemanagement.repository;

import com.example.coursemanagement.model.Course;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class CourseRepository {

    private final List<Course> courses = new ArrayList<>();

    public CourseRepository() {

        courses.add(
                new Course(
                        1,
                        "Java Basic",
                        "ACTIVE",
                        1
                )
        );

        courses.add(
                new Course(
                        2,
                        "Spring Boot",
                        "ACTIVE",
                        2
                )
        );

        courses.add(
                new Course(
                        3,
                        "RESTful API",
                        "INACTIVE",
                        1
                )
        );
    }

    public List<Course> findAll() {
        return courses;
    }

    public Optional<Course> findById(long id) {

        return courses.stream()
                .filter(course -> course.getId() == id)
                .findFirst();
    }

    public Course create(Course course) {

        courses.add(course);

        return course;
    }

    public Course update(long id, Course newCourse) {

        Course course = findById(id)
                .orElseThrow(
                        () -> new RuntimeException(
                                "Không tìm thấy Course với id = " + id
                        )
                );

        course.setTitle(newCourse.getTitle());
        course.setStatus(newCourse.getStatus());
        course.setInstructorId(newCourse.getInstructorId());

        return course;
    }

    public Course deleteById(long id) {

        Course course = findById(id)
                .orElseThrow(
                        () -> new RuntimeException(
                                "Không tìm thấy Course với id = " + id
                        )
                );

        courses.remove(course);

        return course;
    }
}