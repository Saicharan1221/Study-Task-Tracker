package com.codegnan.app.studyTask.entity;

public class CodingTask extends StudyTask {
    public  CodingTask(int id, String title, String subject, String priority, int estimatedMinutes){
        super(id,title,subject,priority,estimatedMinutes);
    }

    @Override
    public String getTaskType(){
        return "Coding";
    }
}
