package ru.gigelectronics.tcptest.client;

import ru.gigelectronics.tcptest.TCPTest;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

import static ru.gigelectronics.tcptest.TCPTest.MODE.GET;

public class TCPClient {
    private String address;
    private int port;
    private Socket client;
    public TCPTest.MODE mode = GET;
    public TCPClient(String address, int port){
        this.address = address;
        this.port = port;
    }
    public void start() {
        try {
            connectServer();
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
            InputStream is = client.getInputStream();
            while (!client.isClosed()) {
                if (is.available() > 0) {
                    int _byte = is.read();
                    log("get "+_byte);
                }
            }
            is.close();
        }
    }

    public void startSend() throws IOException, InterruptedException {
        while (true) {
            OutputStream os = client.getOutputStream();
            while (!client.isClosed()) {
                os.write(119);
                os.flush();
                log("send byte");
                Thread.sleep(100);
            }
            os.close();
        }
    }

    public void connectServer() throws IOException {
        client = new Socket(address, port);
        log("connected");
    }
    public static void log(Object o){
        System.out.println(String.format("[client] %s",o));
    }
}
