public class Main {	
public static int Secondl( int arr[]){
if(arr.length<2) return Integer.MIN_VALUE;

Arrays.sort(arr);

int fmax= arr[arr.length-1];

for(int i=arr.length-2;i>=0;i--){
if(arr[i]<fmax) return arr[i];
}

return Integer.MIN_VALUE;
}
public static void main(String arg[]){
int arr[]={1, 3, 10, 2, 6, 5};

int slar = Secondl(arr);

if(slar != Integer.MIN_VALUE) 
System.out.println(slar);

else{
System.out.println("no second largest element in array");
}
}
}