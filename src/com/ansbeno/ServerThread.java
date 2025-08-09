package com.ansbeno;

import java.io.DataInputStream;
import java.io.IOException;
import java.net.Socket;

public class ServerThread extends Thread {

      private Socket socket;
      private Server server;
      DataInputStream din;

      public ServerThread(Socket s, Server server) {
            this.server = server;
            this.socket = s;
      }

      @Override
      public void run() {
            try {
                  din = new DataInputStream(socket.getInputStream());
                  while (true) {
                        String message = din.readUTF();
                        System.out.println(String.format("message %s received from %s", message, this.socket));
                        server.sendToAll(message);
                  }
            } catch (IOException e) {

                  System.out.println("Stream reading error");
            } finally {
                  server.deleteConnection(this.socket);
            }
      }

}
