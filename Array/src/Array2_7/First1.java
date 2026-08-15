package Array2_7;

public class First1 {

	public static void main(String[] args) {
		
		
int [][] arr=new int[4][4];
		
		for (int i=0;i<4;i++)
		{
			for (int j=0;j<4;j++)
			{
				if(i==j)
				{
					arr[i][j]=1;
				}
				else
				{
					arr[i][j]=0;
					
				}
			}
		}
		
		for (int i=0;i<4;i++)
		{
			for (int j=0;j<4;j++)
			{
				System.out.print(arr[i][j]+" ");
			}
			System.out.println(" ");
		}
		
		boolean one_check=true;
		boolean zero_check=true;
		
		
		for (int i=0;i<4;i++)
		{
			for(int j=0;j<4;j++)
			{
				if (i==j)
				{
					if(arr[i][j] !=1)
					{
						one_check=false;
					}	
					}
					else
					{
						if(arr[i][j] !=0)
						{
							zero_check=false;
							
						}
							
					
				}
			}
		}
			
			if (one_check&&zero_check)
			{
				System.out.println("indentity matrix");
				
			}
			else {
				System.out.println("non indentity matrix");
			
			}
     
		
		
	}

}
