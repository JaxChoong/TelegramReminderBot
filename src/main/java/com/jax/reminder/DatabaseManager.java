package com.jax.reminder;

import java.sql.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import io.github.cdimascio.dotenv.Dotenv;

class DatabaseManager{
  private final Dotenv dotenv = Dotenv.load();
  private final String url = dotenv.get("DB_URL");
  private final String user = dotenv.get("DB_USER");
  private final String password = dotenv.get("DB_PASSWORD");

  private Connection connect() throws SQLException{
    return DriverManager.getConnection(url, user, password);
  }

  public void insertReminder(String message, Instant dueTime){
    String sql = "INSERT INTO reminders (message, due_time, status) VALUES (?,?,0);";
    // try setting up the database connection, and the sql statement
    try (Connection conn = connect(); PreparedStatement pstmt = conn.prepareStatement(sql)){
      // set the first ? with the mssage variable (note that JDBC index starts at 1, not 0)
      pstmt.setString(1, message);
      pstmt.setTimestamp(2, Timestamp.from(dueTime));
      pstmt.executeUpdate();  // this tells JDBC to actually call the INSERT/DELETE/UPDATE commands
    } catch (SQLException e){
      System.err.println("Database Error: " + e.getMessage());
    }
  }

  public List<Reminder> getPendingReminders(){
    List<Reminder> list = new ArrayList<>();
    String sql = "SELECT * FROM reminders WHERE status = 0 AND due_time <= NOW();";
    // setup the db conn and sql statement 
    try(Connection conn = connect(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)){
      while(rs.next()){
        list.add(new Reminder(
              rs.getInt("id"),
              rs.getString("message"),
              rs.getTimestamp("due_time").toInstant()
        ));
      }
    }catch (SQLException e){
      e.printStackTrace();
    }
    return list;
  }
  
  public void markAsSent(int id){
    String sql = "UPDATE reminders SET status = 1 WHERE id = ?";
    try(Connection conn = connect(); PreparedStatement pstmt = conn.prepareStatement(sql)){
      pstmt.setInt(1, id);
      pstmt.executeUpdate();
    }catch (SQLException e){
      e.printStackTrace();
    }
  }
} 
