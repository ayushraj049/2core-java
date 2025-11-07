//write a java program to check no if digit in given no
import java.util.Scanner;
class Digit{
public static void main(String args[]){
Scanner kb=new Scanner(System.in);
System.out.print("enter any no");
int a=kb.nextInt();
if(a<=9 && a>=1){
System.out.print("single digit");
}
else if(a<=99 && a>=10){
System.out.print("two digit no");
}
else if(a<=999 && a>=100){
System.out.print("triple digit");
}
else if(a>999){
System.out.print("no having more then 3 digit");
}
else{
System.out.print("no is negative");
}
}}

