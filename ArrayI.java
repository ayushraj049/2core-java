//write a java program to convert given decimal no to binary no
import java.util.Scanner;
class ArrayI{
public static void main(String args[]){
int arr[]=new int[10];
Scanner kb=new Scanner(System.in);
System.out.println("enter any no");
int n=kb.nextInt();
int i=0;
while(n!=0){
int r=n%2;
arr[i]=r;
i++;
n=n/2;
}
System.out.println("binary number=");
for(i=i-1;i>=0;i--){
System.out.println("\t" + arr[i]);
}
}}



