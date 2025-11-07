//user se input lenge
import java.util.Scanner;

class Add{
public static void main(String args[]){
int n1, n2, n3;
//create obj of class 
Scanner kb=new Scanner(System.in);
n1=kb.nextInt();
System.out.println("enter no 2=");
n2=kb.nextInt();
n3=n1+n2;
System.out.println("addition:"+n3);
}
}

