package com.ansbeno;

import javax.swing.JFrame;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import java.awt.BorderLayout;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.net.UnknownHostException;

public class Client extends JFrame implements Runnable {
      String name;
      DataOutputStream dout;
      DataInputStream din;
      JTextField inputField;
      JTextArea feedTextArea;
      Socket socket;

      public Client(String name, String host, int port) {
            super(name);
            this.name = name;
            this.setLayout(new BorderLayout());
            this.setSize(400, 200);
            this.inputField = new JTextField();
            this.feedTextArea = new JTextArea();
            this.add(inputField, BorderLayout.NORTH);
            this.add(feedTextArea, BorderLayout.CENTER);
            this.inputField.addActionListener(e -> {
                  try {
                        dout.writeUTF(this.name + " says: " + inputField.getText());
                        inputField.setText("");
                  } catch (IOException e1) {

                        System.out.println("Action listener error");
                  }
            });

            try {
                  this.socket = new Socket(host, port);
                  din = new DataInputStream(this.socket.getInputStream());
                  dout = new DataOutputStream(this.socket.getOutputStream());
            } catch (UnknownHostException e1) {

                  e1.printStackTrace();
            } catch (IOException e1) {

                  e1.printStackTrace();
            }
            this.setVisible(true);
            new Thread(this).start();
      }

      @Override
      public void run() {
            while (true) {
                  try {
                        String message = din.readUTF();
                        System.out.println(message);
                        this.feedTextArea.setText(feedTextArea.getText() + "\n" + message);
                  } catch (IOException e) {
                        e.printStackTrace();
                  }
            }
      }

      private void addClosingEvent() {
            this.addClosingEvent();
      }

}
