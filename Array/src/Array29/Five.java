package Array29;

public class Five {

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


	}

}
