import java.util.ArrayList;

public class Practice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] prac = {1,3,4,90,12,46,55,12};
		
		for(int i=0; i<prac.length; i++)
		{
			if (prac[i] % 2==0)
				
		{
			System.out.println(prac[i]);
			break;
		}
			else
			{
				System.out.println(prac[i] + " is not multiple of 2");
			}
		}
		
		ArrayList<String> a = new ArrayList<String>();
		a.add("Nallam");
		a.add("Rednam");
		{
			System.out.println(a.get(1));
		}
		for (int i=0; i<a.size(); i++)
		{
			System.out.println(a.get(i));
		}
		System.out.println("******");
			for(String nam:a)
			{
				System.out.println(nam);
			}
		
			
			// Item is present in Array list
			
			System.out.println(a.contains("Babu"));
			System.out.println("***");++++++++++++
			
			
			String s = new String("Rahul Shetty Acadamy");
			String[] ss = s.split(" ");
			System.out.println(ss[2]);
			

	}
		
		

}
