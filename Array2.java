//write a java program to count no no of positive element and negative element from thr given array
import java.util.Scanner;
class Array2{
public static void main(String args[]){
int arr[]=new arr[10];
Scanner kb=new Scanner(System.in){
int count=0;
int countn=0;

for(int i=0;i<=10;i++){
System.out.printf("enter element index of %d: ",i);
arr[i]=kb.nextInt();
if(arr[i]>0){
count++;
}
else{
countn++;
}
}
System.out.println("no of positive element=" + count);
System.out.println("no of negative element=" + countn);
}
}

