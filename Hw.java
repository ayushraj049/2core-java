//write a java program to print sum sum of digit of the given no
import java.util.Scanner;
class Hw{
public static void main(String args[]){
int n;
int u;
int sum=0;
Scanner am=new Scanner(System.in);
System.out.println("enter no:");
n=am.nextInt();
while(n!=0){
 u=n%10;
sum=sum+u;
n=n/10;

}
System.out.println("sum is=" + sum);
}}


