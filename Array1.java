import java.util.Scanner;
class Array1{
public static void main(String args[]){
/*int arr[]=new int[]{10,20,30,40,50};
System.out.println("size of the array:" + arr.length);
System.out.println("elsement of index 0:" + arr[0]);
System.out.println("elsement of index 1:" + arr[1]);
System.out.println("elsement of index 2:" + arr[2]);
System.out.println("elsement of index 3:" + arr[3]);
System.out.println("elsement of index 4:" + arr[4]);*/


/*int arr[]=new int[5];
Scanner kb=new Scanner (System.in);
System.out.println("enter element of index 0:");
arr[0]=kb.nextInt();
System.out.println("enter element of index 1:");
arr[1]=kb.nextInt();
System.out.println("enter element of index 2:");
arr[2]=kb.nextInt();
System.out.println("enter element of index 3:");
arr[3]=kb.nextInt();
System.out.println("enter element of index 4:");
arr[4]=kb.nextInt();
System.out.println("size of array is:"  + arr.length);
System.out.println("element in index 0"  + arr[0]);

System.out.println("element in index 1"  + arr[1]);
System.out.println("element in index 2"  + arr[2]);
System.out.println("element in index 3"  + arr[3]);
System.out.println("element in index 4"  + arr[4]);*/


int arr[]=new int[5];
Scanner kb=new Scanner(System.in);
int i;
for(i=0;i<arr.length;i++){
System.out.printf("\n enter element index of %d:",i);
arr[i]=kb.nextInt();
}
System.out.println("output of the array");
/*for(i=0;i<arr.length;i++){
System.out.printf("\nElement of %d index %d",i,arr[i]);
}*/

int sum=0;
int avg=0;
for(i=1;i<arr.length;i++){
sum=arr[i]+sum;

}
System.out.println("sum is =" + sum);
System.out.println("avg is=" +  sum/5);




}}