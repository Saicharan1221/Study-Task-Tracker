package com.codegnan.app.studyTask.entity;

public class ReadingTask extends StudyTask{
    public  ReadingTask(int id,String title,String subject,String priority,int estimatedMinutes){
        super(id,title,subject,priority,estimatedMinutes);
    }
    @Override
    public String getTaskType(){
        return "Reading";
    }
}
