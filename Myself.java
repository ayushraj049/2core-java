//write a java program to accept (name,age,gender,phone number)And display them in a formatted way
import java.util.Scanner;
class Myself{
public static void main(String ags[]){
String name;
int age;
char gender;
String phoneNo;
Scanner kb=new Scanner(System.in);
System.out.println("enter ur name:");
name=kb.nextLine();
System.out.println("enter ur age:");
age=kb.nextInt();
System.out.println("enter ur gender:");
gender=kb.next().charAt(0);
System.out.println("enter ur phone no:");
phoneNo=kb.next();
System.out.println("your name is" + name );
System.out.println("your age is" + age);
System.out.println("your gender is" + gender );
System.out.println("your contact number is" +phoneNo );
}
}

