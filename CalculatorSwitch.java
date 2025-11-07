// write a java program to make calculator ising switch case
import java.util.Scanner;
class CalculatorSwitch{
public static void main(String args[]){
Scanner am=new Scanner(System.in);
System.out.println("enter operation to be perform");
char choice =am.next().charAt(0);
int n1,n2;
System.out.println("enter 1st no");
n1=am.nextInt();
System.out.println("enter 2nd no");

n2=am.nextInt();
switch(choice){
case'+':
System.out.println("Addition=" + (n1+n2));
break;
case'-':
System.out.println("substraction=" + (n1-n2));
break;
case'*':
System.out.println("multiplication=" + (n1*n2));
break;
case'/':
System.out.println("Division=" + (n1/n2));
break;
default:
System.out.println("invalid operation");
}
}}



