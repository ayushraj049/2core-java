//write a java program to chek no is perfect or not
import java.util.Scanner;
class PerfectNo{
public static void main(String args[]){
Scanner kb=new Scanner(System.in);
int n;
System.out.println("enter no");
n=kb.nextInt();
int sum=0;
int i=1;
while(i<=n){
if(n%i==0){
sum=sum+i;
}
i++;
}
if(sum==n){
System.out.println("it is perfect no");
}
else{
System.out.println("it is  not perfect no");
}
}}
