package com.example.coursemanagement.repository;

import com.example.coursemanagement.model.Instructor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class InstructorRepository {

    private final List<Instructor> instructors = new ArrayList<>();

    public InstructorRepository() {

        instructors.add(
                new Instructor(
                        1,
                        "Nguyen Van An",
                        "an@gmail.com"
                )
        );

        instructors.add(
                new Instructor(
                        2,
                        "Tran Van Binh",
                        "binh@gmail.com"
                )
        );
    }

    public List<Instructor> findAll() {
        return instructors;
    }

    public Optional<Instructor> findById(long id) {

        return instructors.stream()
                .filter(instructor -> instructor.getId() == id)
                .findFirst();
    }

    public Instructor create(Instructor instructor) {

        instructors.add(instructor);

        return instructor;
    }

    public Instructor update(long id, Instructor newInstructor) {

        Instructor instructor = findById(id)
                .orElseThrow(
                        () -> new RuntimeException(
                                "Không tìm thấy Instructor với id = " + id
                        )
                );

        instructor.setName(newInstructor.getName());
        instructor.setEmail(newInstructor.getEmail());

        return instructor;
    }

    public Instructor deleteById(long id) {

        Instructor instructor = findById(id)
                .orElseThrow(
                        () -> new RuntimeException(
                                "Không tìm thấy Instructor với id = " + id
                        )
                );

        instructors.remove(instructor);

        return instructor;
    }
}