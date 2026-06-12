import java.util.*;
class Sixth
{
public static void main(String[] args)
{
Scanner sc= new Scanner (System.in);
System.out.println("Enter number to be searched");
int n=sc.nextInt();
int A[]= new int [100];
for(int i=0; i<100; i++)
{
A[i]=(int)(Math.random()*100);
}
int c=0;
for(int i=0; i<100; i++)
{
if(A[i]==n){
System.out.println("Found");c=c+1;
break;
}}
if(c==0)
System.out.println("Not found");
System.out.println("algorith is of 0(n^2) complexity");
}
}
