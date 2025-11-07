//WRIE A JAVA PROGRAM TO CHECK GIVEN CHARACTER IS UPPERCASE OR LOWERCASE
//WITHOUT USING AND OPERATOR USING NESTED IF
import java.util.Scanner;
class CheckCharacter{
public static void main(String args[]){
Scanner am=new Scanner(System.in);
System.out.println("enter any character");
char c=am.next().charAt(0);
if(c>='A'){
if(c<='Z'){
System.out.println("this is upper case");
}
System.out.println("this is outer if 1");
}
else if(c>='a'){
if(c<='z'){
System.out.println("this is lower case");
}
System.out.println("this is outer if 2");
}
else{
System.out.println("not a alphabet");
}

}}

