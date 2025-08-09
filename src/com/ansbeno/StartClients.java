package com.ansbeno;

public class StartClients {
      public static void main(String[] args) {
            new Client("user1", "127.0.0.1", 8080);
            new Client("user3", "127.0.0.1", 8080);
            new Client("user2", "127.0.0.1", 8080);
      }
}
