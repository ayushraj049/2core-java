//write a java program to count no no of positive element and negative element from thr given array
import java.util.Scanner;
class Array3{
public static void main(String args[]){
int arr[]=new arr[10];
Scanner kb=new Scanner(System.in){
int even=0;
int odd=0;

for(int i=0;i<=10;i++){
System.out.printf("enter element index of %d: ",i);
arr[i]=kb.nextInt();
if(arr[i]%2==0){
even++;
}
else{
odd++;
}
}
System.out.println("no of positive element=" +even);
System.out.println("no of negative element=" + odd);
}
}

