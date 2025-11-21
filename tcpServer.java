
import.java.io.DataInputStream
import.java.io.DataOutputStream
import.java.net.ServerSocket
import.java.net.Socket
public class TcpServer
public static void main(String[] args) throws Exception{
    int serverPort=2240;
    String clientMsg= "";
    try{
        ServerSocket serverSocket = new ServerSocket(serverPort);
        System.out.println ("Server ascolta porta" + serverPort);
        Socket clientSocket = serverSocket.accept();
        DataInputStream inStream = new DataInputStream(clientSocket.getInputStream());
        DataOutputStream outStream = new DataOutputStream(clientSocket.getOutputStream());
        while(!clientMsg.equals("quit")){
            clientMsg = inStream.readUTF();
            System.out.println("Server: ricevuto messaggio" + clientMsg);
            outStream.writeUTF("Echo from server" + clientMsg);
            outStream.flush();
            System.out.println("Server invio messaggio" + clientMsg);
        }
        serverSocket.close();
        clientSocket.close();
        inStream.close();
        outStream.close();
    }
    catch (Exception e){
        System.out.println(e);
    }
}
