package ru.gigelectronics.tcptest.server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

import static ru.gigelectronics.tcptest.TCPTest.MODE.GET;
import static ru.gigelectronics.tcptest.TCPTest.MODE;

public class TCPServer {
    private int port;
    private ServerSocket serverSocket;
    public MODE mode = GET;

    public TCPServer(int port) {
        this.port = port;
    }

    public void start() {
        try {
            createServer();
            if (mode.equals(GET)) {
                startGet();
            } else {
                startSend();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void startGet() throws IOException {
        while (true) {
            Socket client = serverSocket.accept();
            log("connected");
            InputStream is = client.getInputStream();
            while (client.isBound()) {
                if (is.available() > 0) {
                    int _byte = is.read();
                    log("get "+_byte);
                }
            }
            log("closed");
            is.close();
            client.close();
        }
    }

    public void startSend() throws IOException, InterruptedException {
        while (true) {
            Socket client = serverSocket.accept();
            log("connected");
            OutputStream os = client.getOutputStream();
            while (!client.isClosed()) {
                os.write(119);
                os.flush();
                log("send byte");
                Thread.sleep(100);
            }
            os.close();
            client.close();
        }
    }

    public void createServer() throws IOException {
        serverSocket = new ServerSocket(port);
    }

    public static void log(Object o) {
        System.out.println(String.format("[server] %s", o));
    }
}
