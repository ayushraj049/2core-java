import java.util.Scanner;
class Circle2{
public static void main(String args[]){
float r,ar,cr;
Scanner sk=new Scanner(System.in);
System.out.println("enter radius");
r=sk.nextFloat();
ar=3.14f*r*r;
cr=2*3.14f*r;
System.out.println("area of circle="+ar);
System.out.println("perimeter of circle"+cr); 
}
}