
public class JavaBasics {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] even = {1,34,1,9,92,35,56,76,77};
		
		for(int i=0;i<even.length; i++)
		{
			if(even[i] % 2 ==0)
		 
		    {
			System.out.println(even[i]);
			break;
		    }
			else
			{
				System.out.println(even[i] + " is not multiple of 2");
			}
		}
	} 
		

}
