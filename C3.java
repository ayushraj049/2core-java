import java.util.Scanner;
class C3{
public static void main(String args[]){
int n1,n2,n3;
Scanner kb=new Scanner(System.in);
System.out.println("enter n1:");
n1=kb.nextInt();
System.out.println("enter n2:");
n2=kb.nextInt();
System.out.println("enter n3:");
n3=kb.nextInt();
if(n1>n2 && n1>n3){
System.out.println("no 1 is gearter");
}
if(n2>n1 && n2>n3){
System.out.println("no 2 is graeter");
}
if(n3>n1 && n3>n2){
System.out.println("n3 is greater");
}
if(n3==n1 && n3==n2){
System.out.println("all are equal");
}
}}




