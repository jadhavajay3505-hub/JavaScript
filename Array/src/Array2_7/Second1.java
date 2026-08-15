package Array2_7;

public class Second1 {

	public static void main(String[] args) {
		
	int [][]arr=new int [2][2];
	
	arr[0][0]=1;
	arr[0][1]=0;
	
	
	arr[1][0]=0;
	arr[1][1]=1;

		
	
		
		boolean non_zero_check=true;
		boolean zero_check=true;
		
		
		for(int i=0;i<2;i++)
		{
			for(int j=0;j<2;j++)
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
