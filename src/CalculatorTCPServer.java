import java.net.*;

import java.io.*;
public class CalculatorTCPServer {

    public static void main(String[] args) {
        try(ServerSocket server=new ServerSocket(9090)){
            System.out.println("Server connected to port 9090");
            Socket s=server.accept();
            System.out.println("new client connected");
            BufferedReader in=new BufferedReader(new InputStreamReader(s.getInputStream()));
            PrintWriter out = new PrintWriter(s.getOutputStream(), true);
            String clientMath="" ,operator;
            int firstNum,secendNum;
            while(!clientMath.equals("closed"))
            {
                try {
                    out.println("enter expression : (num op num) or 'close' to exit");
                    clientMath = in.readLine();
                    if (clientMath == null) 
                        break;
                    if(clientMath.equals("close"))
                    {
                        out.println("Client closed");
                        break;
                    }
                    String[] check=new String [3];
                    check=clientMath.split(" ");
                    if(check.length!=3)
                        throw new Exception("ERROR : Invalid expression");
                    firstNum=Integer.parseInt(check[0]);
                    secendNum=Integer.parseInt(check[2]);
                    operator = check[1];
                    if (!operator.equals("+") && !operator.equals("-") && !operator.equals("*") && !operator.equals("/")) 
                        throw new Exception("ERROR : Invalid expression");
                    if(operator.equals("/")&&secendNum==0)              
                        throw new Exception("ERROR: Division by ZERO!");                
                    out.println("valid");
                    switch(operator) {
                    case "+":
                        out.println(firstNum+secendNum);
                        break;
                    case "-":
                        out.println(firstNum-secendNum);
                        break;
                    case "*":
                        out.println(firstNum*secendNum);
                        break;
                    case "/":
                        out.println(firstNum/secendNum);
                    }
                }                           
                catch(NumberFormatException en) {
                    out.println("ERROR : Invalid expression");
                }
                catch(Exception e) {
                    out.println(e.getMessage());
                }
                finally {
                    if (clientMath != null && !clientMath.equals("close"))                  
                        System.out.println("Received expression: "+clientMath);                 
                    else
                        System.out.println("Client requested to close connection.\nClient disconnected");
                }       
                }
                }
        catch (IOException e) {
            e.printStackTrace();
    }
        }       
}
