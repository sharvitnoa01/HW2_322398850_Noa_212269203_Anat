import java.net.*;
import java.util.*;

public class QuoteUDPClient {

    public static void main(String[] args) {
        try {
            InetAddress serverAddress = InetAddress.getByName("localhost");
            DatagramSocket client = new DatagramSocket();
            byte[] buffer = new byte[1024];
            byte[] sendBuffer;
            Scanner scanner = new Scanner(System.in);
            while (true) {
                System.out.println("Enter 'GET' for quote or 'exit' to quit : ");
                String clientMsg = scanner.nextLine();
                sendBuffer = clientMsg.getBytes();
                DatagramPacket sendPacket = new DatagramPacket(sendBuffer, sendBuffer.length, serverAddress, 8080);
                client.send(sendPacket);
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                client.receive(packet);
                String quote = new String(packet.getData(), 0, packet.getLength());
                if (quote.equals("Client finished")) {
                    System.out.println(quote);
                    break;
                }
                System.out.println("Quote received : " + quote + "\n");
            }
            scanner.close();
            client.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


}