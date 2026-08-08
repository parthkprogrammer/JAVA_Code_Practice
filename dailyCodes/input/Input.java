import java.io.*;

class Input {
        public static void main(String []args)throws IOException{
                InputStreamReader isr = new InputStreamReader(System.in);
                BufferedReader br = new BufferedReader(isr);
                String name = br.readLine();
                
		int x=100/3;
		int y=x;
                System.out.println(y);
        }
}
