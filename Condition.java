import java.util.Scanner;
class Condition{
public static void main(String args[]){
Scanner k=new Scanner(System.in);
System.out.println("enter age:");
int age=k.nextInt();
String r=age>18 ? "eligible for vote" :"not eligible for vote";
System.out.println(r);
}
}
