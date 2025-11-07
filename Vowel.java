// write a java program to check given character is vowel or not without using relational operator(==) and logical operator (++)
//make program using switch
import java.util.Scanner;
class Vowel{
public static void main(String args[]){
Scanner am=new Scanner(System.in);
char c=am.next().charAt(0);
switch(c){
case'a':
System.out.println("it is a vowel");// a ke place pe uska askii value likh skte lakin duplicate condition nhi rhna chhye
break;
case'e':
System.out.println("it is a vowel");
break;
case'i':
System.out.println("it is a vowel");
break;
case'o':
System.out.println("it is a vowel");
break;
case'u':
System.out.println("it is a vowel");
break;
default:
System.out.println("it is not a vowel");
}
}}
