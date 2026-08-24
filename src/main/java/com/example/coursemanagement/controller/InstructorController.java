package com.example.coursemanagement.controller;

import com.example.coursemanagement.model.Instructor;
import com.example.coursemanagement.response.ApiResponse;
import com.example.coursemanagement.service.InstructorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/instructors")
public class InstructorController {

    private final InstructorService instructorService;

    @Autowired
    public InstructorController(
            InstructorService instructorService
    ) {
        this.instructorService = instructorService;
    }

    // GET /instructors
    @GetMapping
    public ResponseEntity<ApiResponse<List<Instructor>>> getAll() {

        List<Instructor> instructors =
                instructorService.getAllInstructors();

        ApiResponse<List<Instructor>> response =
                new ApiResponse<>(
                        true,
                        "Lấy danh sách Instructor thành công",
                        instructors
                );

        return ResponseEntity.ok(response);
    }

    // GET /instructors/{id}
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Instructor>> getById(
            @PathVariable long id
    ) {

        try {

            Instructor instructor =
                    instructorService.getInstructorById(id);

            ApiResponse<Instructor> response =
                    new ApiResponse<>(
                            true,
                            "Tìm Instructor thành công",
                            instructor
                    );

            return ResponseEntity.ok(response);

        } catch (RuntimeException e) {

            ApiResponse<Instructor> response =
                    new ApiResponse<>(
                            false,
                            e.getMessage(),
                            null
                    );

            return ResponseEntity
                    .status(404)
                    .body(response);
        }
    }

    // POST /instructors
    @PostMapping
    public ResponseEntity<ApiResponse<Instructor>> create(
            @RequestBody Instructor instructor
    ) {

        Instructor created =
                instructorService.createInstructor(instructor);

        ApiResponse<Instructor> response =
                new ApiResponse<>(
                        true,
                        "Tạo Instructor thành công",
                        created
                );

        return ResponseEntity
                .status(201)
                .body(response);
    }

    // PUT /instructors/{id}
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Instructor>> update(
            @PathVariable long id,
            @RequestBody Instructor instructor
    ) {

        try {

            Instructor updated =
                    instructorService.updateInstructor(
                            id,
                            instructor
                    );

            ApiResponse<Instructor> response =
                    new ApiResponse<>(
                            true,
                            "Cập nhật Instructor thành công",
                            updated
                    );

            return ResponseEntity.ok(response);

        } catch (RuntimeException e) {

            ApiResponse<Instructor> response =
                    new ApiResponse<>(
                            false,
                            e.getMessage(),
                            null
                    );

            return ResponseEntity
                    .status(404)
                    .body(response);
        }
    }

    // DELETE /instructors/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Instructor>> delete(
            @PathVariable long id
    ) {

        try {

            Instructor deleted =
                    instructorService.deleteInstructorById(id);

            ApiResponse<Instructor> response =
                    new ApiResponse<>(
                            true,
                            "Xóa Instructor thành công",
                            deleted
                    );

            return ResponseEntity.ok(response);

        } catch (RuntimeException e) {

            ApiResponse<Instructor> response =
                    new ApiResponse<>(
                            false,
                            e.getMessage(),
                            null
                    );

            return ResponseEntity
                    .status(404)
                    .body(response);
        }
    }
}