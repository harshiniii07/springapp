// ...existing code...
package com.examly.springapp.controller;


import com.examly.springapp.model.Feedback;
import com.examly.springapp.service.FeedbackService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")

public class FeedbackController {

    
    @Autowired
    private FeedbackService feedbackService;
    

    @GetMapping("/feedback/{id}")
    public Feedback getFeedbackById(@PathVariable Long id) {
        return feedbackService.getFeedbackById(id);
    }
    
    @GetMapping("/feedback")
    public List<Feedback> getAllFeedback() {
        return feedbackService.getAllFeedback();
    }

    @GetMapping("/feedback/course/{courseId}")
    public List<Feedback> getCourseFeedback(@PathVariable Long courseId) {
        return feedbackService.getFeedbackByCourseId(courseId);
    }

    @GetMapping("/feedback/faculty/{facultyId}")
    public List<Feedback> getFacultyFeedback(@PathVariable Long facultyId) {
        return feedbackService.getFeedbackByFacultyId(facultyId);
    }

    @PostMapping("/feedback")
    public Feedback feedback(@RequestBody Feedback feedback) {
        return feedbackService.saveFeedback(feedback);
    }

    @PutMapping("/feedback/{id}")
    public Feedback updateFeedback(@PathVariable Long id, @RequestBody Feedback feedback) {
        feedback.setId(id);
        return feedbackService.saveFeedback(feedback);
    }

    @DeleteMapping("/feedback/{id}")
    public void deleteFeedback(@PathVariable Long id) {
        feedbackService.deleteFeedback(id);
    }
}