package com.jax.reminder;

import com.google.gson.Gson;
import java.net.URI;
import java.net.http.*;
import java.util.Map;
import io.github.cdimascio.dotenv.Dotenv;

class TelegramService{
  private final Dotenv dotenv = Dotenv.load();
  private final String token = dotenv.get("BOT_KEY");
  private final String chatId = dotenv.get("CHAT_ID");
  private final HttpClient client = HttpClient.newHttpClient();
  private final Gson gson = new Gson();

  public boolean sendNotification(String text){
    String url = "https://api.telegram.org/bot" + token + "/sendMessage";

    // telegram expects a json with chat_id, text
    Map<String, String> body = Map.of("chat_id", chatId, "text", text);
    String jsonBody = gson.toJson(body);

    HttpRequest request = HttpRequest.newBuilder()
      .uri(URI.create(url))      // sets the destination uri as the url i wrote
      .header("Content-Type", "application/json")    // sets the header to receive json
      .POST(HttpRequest.BodyPublishers.ofString(jsonBody))    // sets the body of the request with our json, but into string
      .build();   // finally actually builds httpRequest object

    try{
      // sends the request, and then take the response from HttpResponse as a string. can use it for debug later
      HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
      // Let's print the actual response from Telegram if it fails!
        if (response.statusCode() != 200) {
            System.err.println("Telegram API Rejected the Request!");
            System.err.println("Status Code: " + response.statusCode());
            System.err.println("Response Body: " + response.body());
        }
      return response.statusCode() == 200;
    }catch(Exception e ){
      e.printStackTrace();
      return false;
    }
  }
}
