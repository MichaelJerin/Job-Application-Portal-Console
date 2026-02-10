package org.jobtracker.model;

public class JobApplication {

    private int id;
    private int userId;
    private String comanyName;
    private String role;
    private JobApplicationStauts applicationStauts;
    private String notes;

    public JobApplication() {
    }

    public JobApplication(int id, int userId, String comanyName, String role, JobApplicationStauts applicationStauts, String notes) {
        this.id = id;
        this.userId = userId;
        this.comanyName = comanyName;
        this.role = role;
        this.applicationStauts = applicationStauts;
        this.notes = notes;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getComanyName() {
        return comanyName;
    }

    public void setComanyName(String comanyName) {
        this.comanyName = comanyName;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public JobApplicationStauts getApplicationStauts() {
        return applicationStauts;
    }

    public void setApplicationStauts(JobApplicationStauts applicationStauts) {
        this.applicationStauts = applicationStauts;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
