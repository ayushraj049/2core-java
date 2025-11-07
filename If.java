//write a java program to compare four no and print which no is greater
import java.util.Scanner;

class If{
public static void main(String args[]){
int n1,n2,n3,n4;
Scanner kb=new Scanner(System.in);
System.out.println("enter n1");
n1=kb.nextInt();
System.out.println("enter n2");
n2=kb.nextInt();
System.out.println("enter n3");
n3=kb.nextInt();
System.out.println("enter n4");
n4=kb.nextInt();
if(n1>n2 && n1>n3 && n1>n4){
System.out.println("n1 is greater");
}
if(n2>n1 && n2>n3 && n2>n4){
System.out.println("n2 is greater");
}
if(n3>n2 && n3>n1 && n3>n4){
System.out.println("n3 is greater");
}
if(n4>n1 && n4>n3 && n4>n2){
System.out.println("n4 is greater");
}
}
}