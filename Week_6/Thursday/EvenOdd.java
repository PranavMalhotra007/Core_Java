import java.util.function.Predicate;
public class EvenOdd
{
	public static void main(String[]args)
	{
		int[]arr = {2,40,50,70,80,30,41,42,63,26,7};
		Predicate<Integer> p1 = i->(i%2==0);
		Predicate<Integer> p2 = i->(i>50);
		System.out.println("Number greater than 50 and even");
		for(Integer num:arr)
		{
			if(p1.and(p2).test(num))
			{
				System.out.println(num);
			}
		}
	}
}