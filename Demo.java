import java.io.*;
class Demo{
    public static void main(String args[])throws IOException{
        File f1=new File("Customer.txt");
        System.out.println("f1: "+f1.exists());
        boolean b=f1.createNewFile();
		System.out.println("Created f1  : "+b); //true
		System.out.println("f1 : "+f1.exists());//true

    }
}
