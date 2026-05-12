package sit707_tasks;

import java.util.ArrayList;
import java.util.List;

public class OnTrackService {

    private List<String> submittedTasks = new ArrayList<>();

    // Login function
    public boolean login(String username, String password) {

        if(username == null || password == null) {
            throw new IllegalArgumentException("Username or password cannot be null");
        }

        return username.equals("student1")
                && password.equals("password123");
    }
    

    // Submit task function
    public boolean submitTask(String taskName, String content) {

        if(taskName == null || taskName.isEmpty()) {
            throw new IllegalArgumentException("Invalid task name");
        }

        if(content == null || content.isEmpty()) {
            throw new IllegalArgumentException("Invalid content");
        }

        // Boundary condition
        if(content.length() > 500) {
            return false;
        }

        submittedTasks.add(taskName);

        return true;
    }

    // View inbox
    public int viewInbox() {
        return submittedTasks.size();
    }

    // Cancel submission
    public boolean cancelSubmission(String taskName) {

        return submittedTasks.remove(taskName);
    }

    // View feedback
    public String viewFeedback(String status) {

        if(status == null || status.isEmpty()) {
            return "Invalid status";
        }

        if(status.equals("Submitted")) {
            return "Your task is waiting for tutor review.";
        }

        if(status.equals("Needs Resubmission")) {
            return "Please update your work and submit again.";
        }

        if(status.equals("Completed")) {
            return "Your task has been completed successfully.";
        }

        return "Unknown task status.";
    }

    // Send message
    public boolean sendMessage(String message) {

        if(message == null || message.isEmpty()) {
            throw new IllegalArgumentException("Message cannot be empty");
        }

        return true;
    }
}