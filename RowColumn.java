//write a java program to print row wise and column wise sum of matrix

class RowColumn{
public static void main(String args[]){

int arr[][]=new int[][]{
{10,20,30},
{40,50,60},
{70,80,90}
};
int r,c;
for(r=0;r<arr.length;r++){
int rsum=0;
for(c=0;c<arr.length;c++){
System.out.print("\t"+arr[r][c]);
rsum=rsum+arr[r][c];
}
System.out.print("\t\t"+rsum);
System.out.println("");
}
}
}



