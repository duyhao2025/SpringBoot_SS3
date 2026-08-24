package com.example.coursemanagement.controller;

import com.example.coursemanagement.model.Course;
import com.example.coursemanagement.response.ApiResponse;
import com.example.coursemanagement.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    @Autowired
    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    // GET /courses
    @GetMapping
    public ResponseEntity<ApiResponse<List<Course>>> getAll() {

        List<Course> courses =
                courseService.getAllCourses();

        ApiResponse<List<Course>> response =
                new ApiResponse<>(
                        true,
                        "Lấy danh sách Course thành công",
                        courses
                );

        return ResponseEntity.ok(response);
    }

    // GET /courses/{id}
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Course>> getById(
            @PathVariable long id
    ) {

        try {

            Course course =
                    courseService.getCourseById(id);

            ApiResponse<Course> response =
                    new ApiResponse<>(
                            true,
                            "Tìm Course thành công",
                            course
                    );

            return ResponseEntity.ok(response);

        } catch (RuntimeException e) {

            ApiResponse<Course> response =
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

    // POST /courses
    @PostMapping
    public ResponseEntity<ApiResponse<Course>> create(
            @RequestBody Course course
    ) {

        Course created =
                courseService.createCourse(course);

        ApiResponse<Course> response =
                new ApiResponse<>(
                        true,
                        "Tạo Course thành công",
                        created
                );

        return ResponseEntity
                .status(201)
                .body(response);
    }

    // PUT /courses/{id}
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Course>> update(
            @PathVariable long id,
            @RequestBody Course course
    ) {

        try {

            Course updated =
                    courseService.updateCourse(
                            id,
                            course
                    );

            ApiResponse<Course> response =
                    new ApiResponse<>(
                            true,
                            "Cập nhật Course thành công",
                            updated
                    );

            return ResponseEntity.ok(response);

        } catch (RuntimeException e) {

            ApiResponse<Course> response =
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

    // DELETE /courses/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Course>> delete(
            @PathVariable long id
    ) {

        try {

            Course deleted =
                    courseService.deleteCourseById(id);

            ApiResponse<Course> response =
                    new ApiResponse<>(
                            true,
                            "Xóa Course thành công",
                            deleted
                    );

            return ResponseEntity.ok(response);

        } catch (RuntimeException e) {

            ApiResponse<Course> response =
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