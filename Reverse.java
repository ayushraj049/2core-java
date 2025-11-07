// write a java program to print the reverse no
import java.util.Scanner;
class Reverse{
public static void main(String args[]){
Scanner am=new Scanner(System.in);
System.out.println("enter no:");
int n=am.nextInt();
int res=0;
int r;
while(n!=0){
r=n%10;
res=res*10+r;
n=n/10;
}
System.out.println("reverse is" + res);
}
}



 