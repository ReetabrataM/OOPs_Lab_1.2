class Third{
public static int prime(int a){
for(int i=2; i<a; i++)
{
if(a%i==0)
return 1;

}
return -1;
}

   public static  void main(String[] args)
{
int[] A= new int [100];
int c=0;
for(int i=1; i<100; i++){
if(prime(i)==-1){
A[c]= i; c++;}
}
for(int i=0; i<c; i++)
System.out.print(A[i]);
}
}

