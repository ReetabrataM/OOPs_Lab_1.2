class Fourth{
   public static void main(String[] args){
int A[][]=new int [4][4];
	for(int i=0; i<4; i++)
		{
int num=1;
for(int j=0; j<=i; j++)
{
	System.out.print(num);
	num=num*(i-j)/(j+1);
A[i][j]=num;
}
System.out.println();
}
}
}

