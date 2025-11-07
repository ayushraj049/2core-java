//write and java program to print no prime no and chek it is prime or not?
import java.util.Scanner;
class PrimeNo{
public static void main(String args[]){
Scanner kb=new Scanner(System.in);
System.out.println("enter no");
int n=kb.nextInt();
int i=1;
int count=0;
while(i<=n){
if(n%i==0){
count++;
}
i++;
}
if(count==2){
System.out.println("this is prime no");
}
else{
System.out.println("this is not prime no");
}
}}









