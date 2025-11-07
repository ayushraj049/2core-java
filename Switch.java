/*Q1. Write a java Program to perform follwoing operation using switch

    Enter Your Choice:
=====================================
Press 1 For Area of Rectangle
Press 2 For Pirameter of Rectangle
Press 3 For Area of Circle
Press 4 For Circumference of Circle
======================================
if(choice==1 || choice==2){
    Read length and Breadth
}
else if(choice==3 || choice==4){
    Read Radius
}else{
    Invalid
}

switch(choice){

}

*/
import java.util.Scanner;
class Switch{
public static void main(String args[]){

Scanner am=new Scanner(System.in);
int l=0;
int b=0;
float r=0;


System.out.println("enter choice ");
int choice=am.nextInt();
if(choice==1 || choice==2){
System.out.println("enter length:");
 l=am.nextInt();
System.out.println("enter width:");
 b=am.nextInt();
}

else if(choice==3 || choice==4){
System.out.println("enter radius:");
 r=am.nextFloat();
}

switch(choice){
case 1:

System.out.println("Area of rectangle=" + (l*b));
break;
case 2:
System.out.println("perimeter of rectangle=" + 2*(l+b));
break;
case 3:
System.out.println("Area of circle=" + (3.14f*r*r));
break;
case 4:
System.out.println("circumference of circle=" + (2*3.14f*r));
break;
default:

System.out.println("invalid option");
}
}}


