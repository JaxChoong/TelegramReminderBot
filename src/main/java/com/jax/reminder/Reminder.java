package com.jax.reminder;

import java.time.Instant;

class Reminder{
  private int id;
  private String message;
  private Instant dueTime;

  public Reminder() {}

  // Convenience constructor for creating new reminders
  public Reminder(int id, String message, Instant dueTime) {
    this.id = id;
    this.message = message;
    this.dueTime = dueTime;
  }

  public int getId(){
    return this.id;
  }
  public void setId(int id){
    this.id = id;
  }
  public String getMessage(){
    return this.message;
  }
  public void setMessage(String message){
    this.message = message;
  }
  public Instant getDueTime(){
    return this.dueTime;
  }
  public void setDueTime(Instant dueTime){
    this.dueTime = dueTime; 
  }

};
