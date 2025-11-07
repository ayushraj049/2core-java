import java.util.Scanner;
//write a program to find and cube and square root of no
class CubeSquare{
public static void main(String args[]){
int n;
Scanner kn=new Scanner(System.in);
System.out.print("enter the no:");
n=kn.nextInt();
int sr=n*n;
int cu=n*n*n;
System.out.println("square root is :" + sr +"& cube root is :" + cu);
}
}