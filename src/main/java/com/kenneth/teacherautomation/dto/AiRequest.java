package com.kenneth.teacherautomation.dto;

public class AiRequest {
    private String toolType;
    private String subject;
    private String gradeLevel;
    private String topic;
    private String instructions;
    private String studentSubmission;

    public String getToolType() {
        return toolType;
    }

    public void setToolType(String toolType) {
        this.toolType = toolType;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getGradeLevel() {
        return gradeLevel;
    }

    public void setGradeLevel(String gradeLevel) {
        this.gradeLevel = gradeLevel;
    }

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

    public String getInstructions() {
        return instructions;
    }

    public void setInstructions(String instructions) {
        this.instructions = instructions;
    }

    public String getStudentSubmission() {
        return studentSubmission;
    }

    public void setStudentSubmission(String studentSubmission) {
        this.studentSubmission = studentSubmission;
    }
}