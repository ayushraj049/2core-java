
import java.util.Scanner;
class A66{
    public static void main(String args[]){
    int arr[][]=new int[3][3];
       
    Scanner scan=new Scanner(System.in);
   
    int r,c;
    for(r=0;r<arr.length;r++){
        for(c=0;c<arr.length;c++){
        System.out.println("Enter Element Index of  "+r+c+" : ");
        arr[r][c]=scan.nextInt();
        }
    }//input

    System.out.println("using for loop output of the 2D Array : ");
    for(r=0;r<arr.length;r++){
        for(c=0;c<arr.length;c++){
        System.out.print("\t"+arr[r][c]);
        }
    System.out.println("");
    }

    System.out.println("using foreach output of the 2D Array : \n");
    for(int []a:arr){
        for(int x:a){
        System.out.print("\t"+x);//10  20   30
        }             //40  50  60
                    // 70  80  90
        System.out.println("");
    }

    }
}