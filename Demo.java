import java.io.*;
class Demo{
    public static void main(String args[])throws IOException{
        File f2=new File("COM");
        System.out.println(f2.exists());
        
        boolean b=f2.mkdir();
        System.out.println(f2.exists());
        
    }
}
