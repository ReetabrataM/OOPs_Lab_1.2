import java.util.*;
class Fifth{
public static void main(String[] args)
{
int A[][]= new int [3][2];
int B[][]=new int [2][3];
for(int i=0; i<3; i++)
{
for(int j=0; j<2; j++)
{
A[i][j]=(int)(Math.random()*10);
}
}
for(int i=0; i<3; i++)
{
for(int j=0; j<2; j++)
{
B[j][i]=A[i][j];
}
}

for(int i=0; i<2; i++)
{
for(int j=0;j<3; j++)
{
System.out.print(B[i][j]);
}
System.out.println();
}
}
}


