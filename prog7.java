// addition of matrices

public class prog7{
    public static void main(String[] args){
        int rows =3;
        int cols=2;

        int[][] A = new int[rows][cols];
        int[][] B= new int[rows][cols];
        int[][] C = new int[rows][cols];

        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                A[i][j]= i+j;
                B[i][j]= i*j;
                C[i][j]= A[i][j] + B[i][j];
            }
        }
        System.out.println("Matrix A: ");
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                System.out.print(A[i][j]  + " ");
            }
            System.out.println();
        }
  
        System.out.println("Matrix B: ");
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                System.out.print(B[i][j]  + " ");
            }
            System.out.println();
        }

        System.out.println("Matrix C: ");
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                System.out.print(C[i][j]  + " ");
            }
            System.out.println();
        }
  
    }
}
