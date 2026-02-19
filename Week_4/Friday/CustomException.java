class ArithmaticException extends Exception {
    public ArithmaticException(String message) {
        super(message);
    }
}
class MyNullPointerException extends Exception {
    public MyNullPointerException(String message) {
        super(message);
    }
}
public class CustomException 
{
    public static void main(String[] args) 
	{
        	try 
		{
			int a  = 10;
			int b = -10;
			String c = null;
			if(b==0)
			{
				throw new ArithmaticException("Number b is less than or is zero");
			}
			if(c == null)
			{
				throw new NullPointerException("String is null");
			}

        	} 
		catch (ArithmaticException e) 
		{
            		System.out.println(e.getMessage());
        	}
		catch (NullPointerException e) 
		{
            		System.out.println(e.getMessage());
        	}
    	}
}

