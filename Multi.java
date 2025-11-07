//write a java program the given character is vowel  or not;

import java.util.Scanner;
class Multi{
public static void main(String args[]){
char c;
Scanner kb=new Scanner(System.in);
System.out.println("enter character");
c=kb.next().charAt(0);
/*if(c=='a' || c=='i' || c=='o' ||c=='u' ||c=='e') {
System.out.println("character is vowel");
}
else{
System.out.print(" character is not vowel");
}*/
if(c>='A' && c<='Z'){

System.out.print(" UPPER CASE");
}
else if(c>='a' && c<='z'){
System.out.println("LOWER CASE");
}
else{
System.out.println("special CASE");
}


}}
