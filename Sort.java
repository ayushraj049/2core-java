//write a java PRogram to sort element of the array in ascending order (isko bubble sort bolte h)
/*class Sort{
public static void main(String args[]){
int arr[]={20,10,30};
System.out.println("before sorting");
for(int x:arr){
System.out.println("\t"+x);
}
for(int i=0;i<arr.length;i++){
for(int j=i+1;j<arr.length;j++){
if(arr[i]>arr[j]){
int c;
c=arr[i];
arr[i]=arr[j];
arr[j]=c;
}
}
}
System.out.println("\nafter sorting");
for(int x:arr){
System.out.println("\t"+x);
}

}}*/
//agr descending me krna h to bs if ke > ke place me < daal denge phir ho jaega
//write a java PRogram to sort element of the array in desccending order (isko bubble sort bolte h)
class Sort{
public static void main(String args[]){
int arr[]={20,10,30};
System.out.println("before sorting");
for(int x:arr){
System.out.println("\t"+x);
}
for(int i=0;i<arr.length;i++){
for(int j=i+1;j<arr.length;j++){
if(arr[i]<arr[j]){
int c;
c=arr[i];
arr[i]=arr[j];
arr[j]=c;
}
}
}
System.out.println("\nafter sorting");
for(int x:arr){
System.out.println("\t"+x);
}

}}

