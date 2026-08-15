package Array29;

public class First {

	public static void main(String[] args) {
	
		
		int [][] arr=new int [3][5];
		
		
		arr[0][0]=10;
		arr[0][1]=20;
		arr[0][2]=30;
		arr[0][3]=40;
		arr[0][4]=12;
		
		
		arr[1][0]=50;
		arr[1][1]=60;
		arr[1][2]=70;
		arr[1][3]=80;
		arr[1][4]=24;
		
		arr[2][0]=90;
		arr[2][1]=100;
		arr[2][2]=110;
		arr[2][3]=120;
		arr[2][4]=54;
		
		for(int i=0;i<3;i++)
		{
			for(int j=0;j<5;j++)
			{
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}

	}

}
