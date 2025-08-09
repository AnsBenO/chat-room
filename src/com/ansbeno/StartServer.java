package com.ansbeno;

public class StartServer {
      public static void main(String[] args) throws Exception {
            Server server = new Server();
            server.listen(8080);

      }
}
