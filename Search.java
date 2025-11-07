//write a java program to search element in an array
import java.util.Scanner;
class Search{
public static void main(String args[]){
int arr[]={20,10,40,30};
Scanner kb=new Scanner(System.in);
int s=kb.nextInt();
int count=-1;
for(int i=0;i<arr.length;i++){
if(arr[i]==s){
count=i+1;
}
}
if(count>0){
System.out.println("element found" +count);
}
else {
System.out.println("element not found");
}
}}

