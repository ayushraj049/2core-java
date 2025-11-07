//write  a java program the given no is even or odd
import java.util.Scanner;
class CheckSwitch{
public static void main(String args[]){
Scanner am=new Scanner(System.in);
System.out.println("enter any no");
int n=am.nextInt();
switch(n%2){
case 0:
System.out.println("this is even no");
break;
case 1:
System.out.println("this is odd no");
break;
}
}}


