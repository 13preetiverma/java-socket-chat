
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;


public class server {

    ServerSocket server;
    Socket socket;
    BufferedReader br;
    PrintWriter out;

    public server(){
        try {
           server = new ServerSocket(7777);
           System.out.println("Ready to accept connection. waiting....");
           socket = server.accept();

           br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
           out = new PrintWriter(socket.getOutputStream());
           
           startReading();
           startWriting();



        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }

    public void startReading(){
        //make thread
        Runnable r1 = ()->{
            System.out.println("server reader started");

            while(true){
                try {
                    String message = br.readLine();
                    if(message.equals("exit")){
                       System.out.println("client terminated the communication");
                       break;
                    }
                    else{
                       System.out.println("client : "+message);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                
            }
            


        };
        new Thread(r1).start();

    }
    
    public void startWriting(){
        System.out.println("server writer started");

        //make thread
        Runnable r2 = ()->{

            while(true){
                try {
                    BufferedReader br1 = new BufferedReader(new InputStreamReader(System.in));
                    String content = br1.readLine();
                    out.println(content);
                    out.flush();

                } catch (Exception e) {
                    e.printStackTrace();
                }
                
            }
            
        };
        new Thread(r2).start();
    }



    public static void main(String args[]){
         System.out.println("this is server");
         new server();
    }
    
    
}
