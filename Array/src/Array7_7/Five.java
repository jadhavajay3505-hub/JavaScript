package Array7_7;

import java.util.Scanner;

public class Five {

	public static void main(String[] args) {
		
		Scanner scan=new Scanner(System.in);
	       
	       System.out.println("enter the rows:");

	        int rows=scan.nextInt();
	        int[][] arr=new int[rows][];
	       
	       
	        for(int i=0;i<rows;i++)
	        {
	            System.out.println("please enter the column for row : -  "+ i);
	            int columns=scan.nextInt();
	            arr[i]=new int[columns];
	        }
	       
	        for(int i=0;i<arr.length;i++)
	        {
	            for(int j=0;j<arr[i].length;j++)
	            {
	                System.out.println("Row :-"+ i+"" +"Column :-"+j);
	                arr[i][j]=scan.nextInt();
	            }
	        }
	       
	        int sum =0;
	       
	        for(int i=0;i<arr.length;i++)
	        {
	            for(int j=0;j<arr[i].length;j++)
	            {
	                System.out.print(arr[i][j]+" ");
	                sum=sum+arr[i][j];
	            }
	            System.out.println();
	        }
		
		System.out.println("sum"+sum);
		
		
		if (sum%2==0)
		{
		System.out.println("Sum Is Even");
		}
		else
		{
			System.out.println("Sum Is Odd");
		}
	}

}
