import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.*;

public class CalculatorTCPClient {

    public static void main(String[] args) {
        try(Socket client=new Socket("localhost",9090)){
            BufferedReader in=new BufferedReader(new InputStreamReader(client.getInputStream()));
            PrintWriter out = new PrintWriter(client.getOutputStream(), true);
            BufferedReader stdIn=new BufferedReader(new InputStreamReader(System.in));
            String math="";
            String str="";
            boolean chk=false;      
            while(!math.equals("close"))
            {
                while(true)
                {
                    str = in.readLine();
                    if (str == null) 
                        break;
                    System.out.println(str);
                    math = stdIn.readLine();
                    out.println(math);
                    if (math.equals("close"))
                        break;
                    str = in.readLine();
                    if (str == null)
                        break;
                    if(str.equals("valid")) {
                        chk = true;
                        break;
                    }
                    System.out.println(math + " = " + str);
                }

                if (math.equals("close")) {
                    str = in.readLine(); 
                    System.out.println(str);
                    break;
                }
                if (chk) {
                    str = in.readLine();
                    System.out.println(math + " = " + Float.parseFloat(str));
                    chk = false;
                }
            }
        }
        catch (IOException e) {
            e.printStackTrace();
        }
}
}

