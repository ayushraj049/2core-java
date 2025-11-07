//write a java program to create a basic calculator
import java.util.Scanner;
class Calculator{
public static void main(String srgs[]){
Scanner am=new Scanner(System.in);
System.out.println("enter operation to be performed");
char c=am.next().charAt(0);
System.out.println("enter 1st no");
int n1=am.nextInt();
System.out.println("enter 2nd no");
int n2=am.nextInt();
if(c=='+'){
 int sum=n1+n2;
System.out.println("sum is="+ sum);
}
else if(c=='-'){
 int diff=n1-n2;
System.out.println("difference is="+ diff);
}
else if(c=='*'){
 int mul=n1*n2;
System.out.println("multiplication is="+ mul);
}
else if(c=='/'){
 int div=n1/n2;
System.out.println(" division is="+ div);
}
}}





