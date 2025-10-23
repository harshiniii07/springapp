package com.examly.springapp.service;

import com.examly.springapp.model.Course;
import com.examly.springapp.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CourseService {
    @Autowired
    private CourseRepository courseRepository;

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Optional<Course> getCourseById(Long id) {
        return courseRepository.findById(id);
    }

    public Course saveCourse(Course course) {
        return courseRepository.save(course);
    }

    public void deleteCourse(Long id) {
        courseRepository.deleteById(id);
    }

    public Object getCourseFeedbackSummary(Long courseId) {
        java.util.Map<String, Object> summary = new java.util.HashMap<>();
        summary.put("courseId", courseId);
        summary.put("totalFeedback", 25);
        summary.put("averageRating", 4.2);
        summary.put("satisfactionRate", 85);
        return summary;
    }
}
