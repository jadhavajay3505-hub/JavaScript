package Array2_7;

public class Second {

	public static void main(String[] args) {
int [][] arr=new int[3][3];
		
		
		int counter=1;
		
		for (int i=0;i<3;i++)
		{
			for (int j=0;j<3;j++)
			{
				if(i==j) {
				arr[i][j]=counter;
				counter++;
				}
				else
				{
					arr[i][j]=0;
				}
				
			}
			
		}
		
		for(int i=0;i<3;i++)
		{
			for(int j=0;j<3;j++)
			{
				System.out.print(arr[i][j] +" ");
			}
			System.out.println();
		}
		
		boolean non_zero_check=true;
		boolean zero_check=true;
		
		
		for(int i=0;i<3;i++)
		{
			for(int j=0;j<3;j++)
			{
				if(i==j)
				{
					if(arr[i][j]==0) 
					{
						non_zero_check=false;
					}
				}
				else
				{
					if(arr[i][j]!=0)
					{
						zero_check=false;
					}
				}
			}
		}
		
		if (non_zero_check && zero_check)
		{
			System.out.println("diagonal");
		}
		else
		{
			System.out.println("non-diagonal");
		}
		
		
		
		
	}

}
