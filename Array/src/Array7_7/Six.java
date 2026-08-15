package Array7_7;

public class Six {

	public static void main(String[] args) {
		
		
		//FIND THE MISSING NUMBER
		
		int[] arr= {4,1,9,10};
		//int sum=0;
		
		for (int i=1;i<=10;i++)
		{
			boolean flag=false;
			
			for(int j=0;j<arr.length;j++)
			{
				if(arr[j]==i)
				{
					flag=true;
					//sum=sum+i;
				}
			}
			if (flag==true)
			{
				
			}
			else
			{
				System.out.println(i);
			}
		}
//System.out.println(sum);
	}

}
