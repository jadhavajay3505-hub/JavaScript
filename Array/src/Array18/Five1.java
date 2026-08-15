package Array18;

public class Five1 {

	public static void main(String[] args) {
		int[]arr= {1,2,3,4,5,6,7,8,9};
		
		/**
		 * 
		 * 
		 * 
		 */
		int lowest=0;
		int highest =100;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]<lowest)
			{
				lowest =arr[i];
			}
		}
		System.out.println(lowest);

	}

}
