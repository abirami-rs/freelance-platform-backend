package com.freelancingplatform.freelancer.project.exception;
public class ProjectNotFoundException extends RuntimeException{
    public ProjectNotFoundException(String message){
        super(message);
    }
}
