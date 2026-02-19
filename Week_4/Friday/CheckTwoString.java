import java.util.Arrays;
class CheckTwoString
{
	public static void main(String[]args)
	{
		String s1 = new String("Motherinlaw").toLowerCase();
		String s2 = new String("HitlerWoman").toLowerCase();
		char[] c1 = s1.toCharArray();
		char[] c2 = s2.toCharArray();
		Arrays.sort(c1);
		Arrays.sort(c2);
		System.out.println(check(c1,c2));
	}	
	public static boolean check(char[] c1 , char[] c2)
	{
		if(c1.length != c2.length)return false;
		for(int i=0;i<c1.length;i++)
		{
			if(c1[i]!=c2[i])return false;
		}
		return true;
	}
}
