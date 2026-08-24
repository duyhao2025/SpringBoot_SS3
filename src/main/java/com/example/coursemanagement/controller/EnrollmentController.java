package com.example.coursemanagement.controller;

import com.example.coursemanagement.model.Enrollment;
import com.example.coursemanagement.response.ApiResponse;
import com.example.coursemanagement.service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/enrollments")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    @Autowired
    public EnrollmentController(
            EnrollmentService enrollmentService
    ) {
        this.enrollmentService = enrollmentService;
    }

    // GET /enrollments
    @GetMapping
    public ResponseEntity<ApiResponse<List<Enrollment>>> getAll() {

        List<Enrollment> enrollments =
                enrollmentService.getAllEnrollments();

        ApiResponse<List<Enrollment>> response =
                new ApiResponse<>(
                        true,
                        "Lấy danh sách Enrollment thành công",
                        enrollments
                );

        return ResponseEntity.ok(response);
    }

    // GET /enrollments/{id}
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Enrollment>> getById(
            @PathVariable long id
    ) {

        try {

            Enrollment enrollment =
                    enrollmentService.getEnrollmentById(id);

            ApiResponse<Enrollment> response =
                    new ApiResponse<>(
                            true,
                            "Tìm Enrollment thành công",
                            enrollment
                    );

            return ResponseEntity.ok(response);

        } catch (RuntimeException e) {

            ApiResponse<Enrollment> response =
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

    // POST /enrollments
    @PostMapping
    public ResponseEntity<ApiResponse<Enrollment>> create(
            @RequestBody Enrollment enrollment
    ) {

        Enrollment created =
                enrollmentService.createEnrollment(enrollment);

        ApiResponse<Enrollment> response =
                new ApiResponse<>(
                        true,
                        "Tạo Enrollment thành công",
                        created
                );

        return ResponseEntity
                .status(201)
                .body(response);
    }

    // PUT /enrollments/{id}
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Enrollment>> update(
            @PathVariable long id,
            @RequestBody Enrollment enrollment
    ) {

        try {

            Enrollment updated =
                    enrollmentService.updateEnrollment(
                            id,
                            enrollment
                    );

            ApiResponse<Enrollment> response =
                    new ApiResponse<>(
                            true,
                            "Cập nhật Enrollment thành công",
                            updated
                    );

            return ResponseEntity.ok(response);

        } catch (RuntimeException e) {

            ApiResponse<Enrollment> response =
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

    // DELETE /enrollments/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Enrollment>> delete(
            @PathVariable long id
    ) {

        try {

            Enrollment deleted =
                    enrollmentService.deleteEnrollmentById(id);

            ApiResponse<Enrollment> response =
                    new ApiResponse<>(
                            true,
                            "Xóa Enrollment thành công",
                            deleted
                    );

            return ResponseEntity.ok(response);

        } catch (RuntimeException e) {

            ApiResponse<Enrollment> response =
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