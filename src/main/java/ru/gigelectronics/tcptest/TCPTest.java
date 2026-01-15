package ru.gigelectronics.tcptest;

import ru.gigelectronics.tcptest.client.TCPClient;
import ru.gigelectronics.tcptest.server.TCPServer;

public class TCPTest {
    public static void main(String[] args) {
        if (args.length == 0){
            printHelp();
        }else{
            String arg1 = args[0];
            switch (arg1){
                case "client":{
                    if(args.length<3){
                        printHelpClient();
                    }else {
                        try{
                            String address = args[1];
                            int port = Integer.parseInt(args[2]);
                            TCPClient client = new TCPClient(address, port);
                            if (args.length==4) client.mode = args[3].equals("send")?MODE.SEND:MODE.GET;
                            client.start();
                        }catch (Exception e){
                            log(e.getMessage());
                        }
                    }
                    break;
                }
                case "server":{
                    if (args.length<2){
                        printHelpServer();
                    }else {
                        try{
                            int port = Integer.parseInt(args[1]);
                            TCPServer server = new TCPServer( port);
                            if (args.length==3) server.mode = args[2].equals("send")?MODE.SEND:MODE.GET;
                            server.start();
                        }catch (Exception e){
                            log(e.getMessage());
                        }
                    }
                    break;
                }
                default: printHelp();
            }
        }
    }
    private static void printHelp(){
        log("Using:");
        log("   TCPTest server <port> [mode]");
        log("   TCPTest client <address> <port> [mode]");
        log("   [mode] can be \"get\" or \"send\", default \"get\"");
        log("examples:");
        log("   TCPTest server 8888 get");
        log("   TCPTest client 127.0.0.1 8888 send");
    }
    private static void printHelpServer(){
        log("Use \"server <port> [mode]\"");
    }
    private static void printHelpClient(){
        log("Use \"client <address> <port> [mode]\"");
    }
    public static void log(Object o){
        System.out.println(o);
    }
    public enum MODE {
        GET,
        SEND
    }
}
