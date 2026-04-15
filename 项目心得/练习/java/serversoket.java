import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;
class serversoket{
    public static void main(String[] args ){
        ServerSocket serversocket = null;
        try{
            serversocket = new ServerSocket(1024);
            System.out.println("服务已启动,等待连接");
            final Socket socket = serversocket.accept();
            String ip = socket.getInetAddress().getHostAddress();
            System.out.println("客户端已连接ip:"+ip+" 端口:"+socket.getPort());
            InputStream inputstream = socket.getInputStream();
            InputStreamReader inputstreamreader = new InputStreamReader(inputstream,"utf8");
            BufferedReader bufferedreader = new BufferedReader(inputstreamreader);
            new Thread(()->{
                    boolean a =true;
                    while (a){
                        try{
                        String readdata = bufferedreader.readLine();
                        System.out.println("客户端："+readdata);
                        if(readdata.equals("0")){
                            a=false;
                        }
                    }catch(Exception e){
                            e.printStackTrace();
                        }
                    }
            }).start();
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}