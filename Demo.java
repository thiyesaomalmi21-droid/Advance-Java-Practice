import java.io.*;
class Demo{
    public static void main(String args[])throws IOException{
        File f1=new File("Omalmi.txt");
        System.out.println(f1.exists());
        
        boolean b=f1.createNewFile();
        System.out.println("Created: "+b);
        System.out.println(f1.exists());
    }
}
