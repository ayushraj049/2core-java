//write a java to chek no is duck or not
import java.util.Scanner;
class Duck{
public static void main(String args[]){
Scanner kb=new Scanner(System.in);
System.out.println("enter no");
int n=kb.nextInt();
int count=0;
for( ;n!=0;){
int r=n%10;
if(r==0){
count++;
}
n=n/10;
}
if(count!=0){
System.out.println("this is  a duck no");
}
else{
System.out.println("this is not a duck no");
}
}}


