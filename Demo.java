import java.io.*;
class Demo{
    public static void main(String args[]){
        File f1=new File("../Com");//Relative path
        System.out.println(f1.exists());
        
        File f2=new File("D:/Advance Java/Com");
        System.out.println(f2.exists());  
    }
}
