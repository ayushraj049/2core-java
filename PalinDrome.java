// write a java program to print the reverse no
import java.util.Scanner;
class PalinDrome{
public static void main(String args[]){
Scanner am=new Scanner(System.in);
System.out.println("enter no:");
int n=am.nextInt();
int m=n;
int res=0;
while(n!=0){
int r=n%10;
res=res*10+r;
n=n/10;
}
if(m==res){
System.out.println("this is palindrome no");
}
else{
System.out.println("this is not palindrome no");
}
}}
