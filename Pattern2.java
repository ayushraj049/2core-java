//WRITE A JAVA PROGRAM TO PRINT A PATTERN CAPITAL LETTER
class Pattern2{
public static void main(String args[]){
int r,c;
int n=64;
for(r=1;r<=5;r++){
for(c=1;c<=r;c++){
System.out.print((char)(n+r));
}
System.out.println();
}
}}