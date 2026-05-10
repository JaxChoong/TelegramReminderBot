package com.jax.reminder;

import java.util.List;

public class ReminderDaemon{
  private final DatabaseManager db = new DatabaseManager();
  private final TelegramService telegram = new TelegramService(); 
  
  public void run(){
    System.out.println("Daemon started... Watching for reminders.");
    while(true){
      // get due reminders from db
      List<Reminder> due = db.getPendingReminders();
      // loop through each reminder, and send the nitifaction via telegram 
      for(Reminder r: due){
        if(telegram.sendNotification("🔔 REMINDER: " + r.getMessage())){
          db.markAsSent(r.getId());
          System.out.println("Sent: " + r.getMessage());
        }
      }

      try{
        Thread.sleep(15000); // sleep for 15 seconds, so that you only poll every15 secs
      }catch(InterruptedException e){
        break;
      }
    }
  }
}
