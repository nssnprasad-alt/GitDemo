
public class SellIntroduction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num = 5;
		String chr ="ram";
		char  chars = 'a';
		double dec = 5.99;
		
		// Arrays-
		int[] arr = new int[5];
		arr[0]= 1;
		arr[1]= 2;
		arr[2]= 3;
		arr[3]= 4;
		arr[4]= 5;
		
		int [] arr2 = {1,2,3,4,5};
		
		//for loop
		for(int i =0; i< arr.length; i++)
		{
			System.out.println(arr[i]);
		}
        for(int i=1; i<arr.length; i++)
		{
		    System.out.println(arr[i]);
		}
		String[] name = {"kohli", "rahul","dhoni"};
		
		for (int i=0; i<name.length;i++)
		{
			System.out.println(name[i]);
		}
		for(String s : name)
		{
			System.out.println(s);-+
		}
       }

}