//write a java program to take (name)input from user and display it as a greeting message
import java.util.Scanner;
class Name{
public static void main(String args[]){
String name;
Scanner kb=new Scanner(System.in);
System.out.println("enter name:");
name=kb.nextLine();
System.out.println("happiest birthday"+name);
}
}

