import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class socket {
    public static void main(String[] args){
        Socket socket = null;
        try{
            socket = new Socket("127.0.0.1",1024);
            OutputStream outputStream = socket.getOutputStream();
            PrintWriter printwriter= new PrintWriter(new OutputStreamWriter(outputStream,"utf8"));
            System.out.println("请输入内容：");
            new Thread(()->{
                boolean a = true;
                Scanner scanner = new Scanner(System.in,"utf8");
                while(a){
                String input = scanner.nextLine();
                printwriter.println(input);
                printwriter.flush();
                if( input.equals("0")){
                    a=false;
                }}
        }).start();
            
        }catch(Exception e){
            e.printStackTrace(); 
        }
    }
}
