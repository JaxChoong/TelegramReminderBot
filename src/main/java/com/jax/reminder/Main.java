package com.jax.reminder;

import java.time.Instant;
import com.google.gson.Gson;
import java.util.Map;

public class Main{
  public static void main(String args[]){
    if(args.length == 0){
      System.out.println("Usage: add <seconds> <msg> | daemon");
      return;
    }

    String mode = args[0];

    if(mode.equals("add")){
      int seconds = Integer.parseInt(args[1]);
      String msg = args[2];
      Instant due = Instant.now().plusSeconds(seconds);

      new DatabaseManager().insertReminder(msg, due);

      // confirm to telegram immediately.
      new TelegramService().sendNotification("Saved! I'll remind you to " + msg);
      
      System.out.println(new Gson().toJson(Map.of("status", "success", "reminder", msg)));
    }else if(mode.equals("daemon")){
      new ReminderDaemon().run();
    }
  }
}
