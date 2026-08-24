package com.example.coursemanagement.repository;

import com.example.coursemanagement.model.Enrollment;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class EnrollmentRepository {

    private final List<Enrollment> enrollments = new ArrayList<>();

    public EnrollmentRepository() {

        enrollments.add(
                new Enrollment(
                        1,
                        "Nguyen Minh",
                        1
                )
        );

        enrollments.add(
                new Enrollment(
                        2,
                        "Tran Thanh",
                        1
                )
        );

        enrollments.add(
                new Enrollment(
                        3,
                        "Le Hoang",
                        2
                )
        );
    }

    public List<Enrollment> findAll() {
        return enrollments;
    }

    public Optional<Enrollment> findById(long id) {

        return enrollments.stream()
                .filter(enrollment -> enrollment.getId() == id)
                .findFirst();
    }

    public Enrollment create(Enrollment enrollment) {

        enrollments.add(enrollment);

        return enrollment;
    }

    public Enrollment update(long id, Enrollment newEnrollment) {

        Enrollment enrollment = findById(id)
                .orElseThrow(
                        () -> new RuntimeException(
                                "Không tìm thấy Enrollment với id = " + id
                        )
                );

        enrollment.setStudentName(newEnrollment.getStudentName());
        enrollment.setCourseId(newEnrollment.getCourseId());

        return enrollment;
    }

    public Enrollment deleteById(long id) {

        Enrollment enrollment = findById(id)
                .orElseThrow(
                        () -> new RuntimeException(
                                "Không tìm thấy Enrollment với id = " + id
                        )
                );

        enrollments.remove(enrollment);

        return enrollment;
    }
}