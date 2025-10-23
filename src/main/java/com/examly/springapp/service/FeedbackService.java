package com.examly.springapp.service;

import com.examly.springapp.model.Feedback;
import com.examly.springapp.repository.FeedbackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FeedbackService {
    @Autowired
    private FeedbackRepository feedbackRepository;

    public List<Feedback> getAllFeedback() {
        return feedbackRepository.findAll();
    }

    public Feedback saveFeedback(Feedback feedback) {
        return feedbackRepository.save(feedback);
    }

    public void deleteFeedback(Long id) {
        feedbackRepository.deleteById(id);
    }

    public Feedback getFeedbackById(Long id) {
        return feedbackRepository.findById(id).orElse(null);
    }

    public List<Feedback> getFeedbackByCourseId(Long courseId) {
        return feedbackRepository.findAll().stream()
            .filter(f -> courseId.equals(f.getCourseId()))
            .toList();
    }

    public List<Feedback> getFeedbackByFacultyId(Long facultyId) {
        return feedbackRepository.findAll().stream()
            .filter(f -> facultyId.equals(f.getInstructorId()))
            .toList();
    }
}
