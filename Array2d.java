import java.util.Scanner;
class Array2d{
public static void main(String args[]){
int arr[][]=new int[3][3];
Scanner kb=new Scanner(System.in);
System.out.println("enter element index of 00:");
arr[0][0]=kb.nextInt();
System.out.println("enter element index of 01:");
arr[0][1]=kb.nextInt();
System.out.println("enter element index of 02:");
arr[0][2]=kb.nextInt();

System.out.println("enter element index of 10:");
arr[1][0]=kb.nextInt();
System.out.println("enter element index of 11:");
arr[1][1]=kb.nextInt();
System.out.println("enter element index of 12:");
arr[1][2]=kb.nextInt();

System.out.println("enter element index of 20:");
arr[2][0]=kb.nextInt();
System.out.println("enter element index of 21:");
arr[2][1]=kb.nextInt();
System.out.println("enter element index of 22:");
arr[2][2]=kb.nextInt();


              System.out.println(arr[0][0]+"\t"+arr[0][1]+"\t"+arr[0][2]);
              System.out.println(arr[1][0]+"\t"+arr[1][1]+"\t"+arr[1][2]);
              System.out.println(arr[2][0]+"\t"+arr[2][1]+"\t"+arr[2][2]);
}}
