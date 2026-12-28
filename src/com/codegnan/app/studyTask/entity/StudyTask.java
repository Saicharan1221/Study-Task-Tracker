package com.codegnan.app.studyTask.entity;

public abstract  class StudyTask {
    private int id;
    private int estimatedMinutes;
    private String title;
    private String subject;
    private String priority;
    private TaskStatus status;

    public StudyTask(int id,String title,String subject,String priority,int estimatedMinutes){
        this.id=id;
        this.estimatedMinutes=estimatedMinutes;
        this.title=title;
        this.subject=subject;
        this.priority=priority;
        this.status = TaskStatus.PENDING;
    }

    public int getId() {
        return id;
    }

    public int getEstimatedMinutes() {
        return estimatedMinutes;
    }

    public String getPriority() {
        return priority;
    }

    public String getSubject() {
        return subject;
    }

    public String getTitle() {
        return title;
    }

   public TaskStatus getStatus() {
        return status;
    }
    
    // mark as completed
    public void markDone(){
        status=TaskStatus.DONE;
    }

    public void markPending() {
        status = TaskStatus.PENDING;
    }

    // ABSTRACT METHOD
    public abstract String getTaskType();
}
