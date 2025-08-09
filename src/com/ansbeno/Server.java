package com.ansbeno;

import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Enumeration;
import java.util.Hashtable;

public class Server {
      Hashtable<Socket, DataOutputStream> clients = new Hashtable<>();
      int port = 8080;

      public void server(int port) {
            this.listen(port);
      }

      public void listen(int port) {
            try {
                  ServerSocket ss = new ServerSocket(port);
                  System.out.println("Server listening on port: " + port);
                  while (true) {
                        Socket s = ss.accept();
                        System.out.println("Connection established with " + s);
                        DataOutputStream dout = new DataOutputStream(s.getOutputStream());
                        clients.put(s, dout);
                        new ServerThread(s, this).start();
                  }
            } catch (IOException e) {
                  System.out.println("Error while listening");

            }

      }

      public void sendToAll(String message) {
            synchronized (this.clients) {
                  for (Enumeration<DataOutputStream> e = clients.elements(); e.hasMoreElements();) {
                        try {
                              DataOutputStream dout = e.nextElement();
                              dout.writeUTF(message);
                              System.out.println("Publishing message: " + message);
                        } catch (IOException e1) {
                              e1.printStackTrace();
                        }

                  }
            }
      }

      public void deleteConnection(Socket s) {
            synchronized (this.clients) {
                  System.out.println("removing connection from " + s);
                  this.clients.remove(s);
            }
      }
}
