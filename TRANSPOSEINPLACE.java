import java.util.*;
public class TransposeInplace 
{
    

public static void main(String[] args)

{
    Scanner sc = new Scanner(System.in);
    int row = 4;
    int col = 4;
    char[][] matrix = new char[row][col];
    for(int i=0;i<matrix.length;i++)
    {
        for(int j=0;j<matrix[0].length;j++)
        {
            matrix[i][j] = sc.next().charAt(0);
        }
    }
   //transpose

   for(int i=0;i<matrix.length;i++)
   {
    for(int j=0;j<=i;j++)
    {
       //swapping logic

      char temp = matrix[i][j];
      matrix[i][j] = matrix[j][i];
      matrix[j][i] = temp;

    }
   }
   for (int i = 0; i < row; i++) {
    for (int j = 0; j < col; j++) {
        System.out.print(matrix[i][j] + " ");   
    }
    System.out.println();                        
}


}



}

