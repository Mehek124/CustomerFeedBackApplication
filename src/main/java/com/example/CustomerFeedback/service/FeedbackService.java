package com.example.CustomerFeedback.service;

import com.example.CustomerFeedback.dto.FeedbackDTO;
import com.example.CustomerFeedback.entity.Feedback;
import com.example.CustomerFeedback.entity.User;
import com.example.CustomerFeedback.repository.FeedbackRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class FeedbackService {

    private final FeedbackRepository feedbackRepository;

    public FeedbackDTO addFeedback(String content, User user) {
        Feedback feedback = new Feedback(null, content, LocalDateTime.now(), LocalDateTime.now(), user);
        return toDTO(feedbackRepository.save(feedback));
    }

    public FeedbackDTO editFeedback(Long id, String content, User user) {
        Feedback feedback = feedbackRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Feedback not found"));
        if (!feedback.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized to edit this feedback");
        }
        feedback.setContent(content);
        feedback.setUpdatedAt(LocalDateTime.now());
        return toDTO(feedbackRepository.save(feedback));
    }

    public List<FeedbackDTO> getFeedbackByUser(User user) {
        return feedbackRepository.findByUser(user).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public List<FeedbackDTO> getAllFeedback() {
        return feedbackRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public FeedbackDTO getFeedbackById(Long id) {
        return toDTO(feedbackRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Feedback not found")));
    }

    public void deleteFeedback(Long id) {
        feedbackRepository.deleteById(id);
    }

    public FeedbackDTO adminEditFeedback(Long id, String content) {
        Feedback feedback = feedbackRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Feedback not found"));
        feedback.setContent(content);
        feedback.setUpdatedAt(LocalDateTime.now());
        return toDTO(feedbackRepository.save(feedback));
    }

    private FeedbackDTO toDTO(Feedback feedback) {
        return new FeedbackDTO(
                feedback.getId(),
                feedback.getContent(),
                feedback.getCreatedAt(),
                feedback.getUpdatedAt(),
                feedback.getUser().getUsername()
        );
    }
}
