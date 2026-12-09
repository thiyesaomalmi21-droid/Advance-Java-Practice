import java.io.*;
class Demo{
    public static void main(String args[]){
        File f1=new File("Demo.java");
        File f2=new File("Com");
        System.out.println(f1.exists());
        System.out.println(f2.exists());
        
        System.out.println("Demo ia file : "+f1.isFile());
        System.out.println("Com is a file :"+f2.isFile());
        System.out.println("Demo is a directory :"+f1.isDirectory());
        System.out.println("Com is a directory :"+f2.isDirectory());
    }
}
