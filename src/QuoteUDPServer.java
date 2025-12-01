import java.net.*;

public class QuoteUDPServer {

    public static void main(String[] args) {
        try {
            DatagramSocket server = new DatagramSocket(8080);
            System.out.println("UDP Quote server listening on port 8080");
            String[] quotes = { "The only thing we have to fear is fear itself",
                    "The journey of a thousand miles begins with a single step",
                    "Be the change that you wish to see in the world", "Not all those who wander are lost",
                    "All that glitters is not gold" };
            byte[] buffer = new byte[1024];
            byte[] sendBuffer;
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
            String quote;
            String clientMsg;
            while (true) {
                server.receive(packet);
                clientMsg = new String(packet.getData(), 0, packet.getLength());
                InetAddress address = packet.getAddress();
                int clientPort = packet.getPort();
                if (clientMsg.equals("exit")) {
                    String send = "Client finished";
                    sendBuffer = send.getBytes();
                    DatagramPacket packets = new DatagramPacket(sendBuffer, sendBuffer.length, address, clientPort);
                    server.send(packets);
                    break;
                }
                System.out.println("Request received : " + clientMsg);
                int index = (int) (Math.random() * quotes.length);
                quote = quotes[index];
                sendBuffer = quote.getBytes();
                DatagramPacket sendPacket = new DatagramPacket(sendBuffer, sendBuffer.length, address, clientPort);
                server.send(sendPacket);
            }
            System.out.println("Request received : " + clientMsg);
            System.out.println("Server shutting down");
            server.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }

}