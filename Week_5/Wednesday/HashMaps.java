import java.util.HashMap;
import java.util.Map;
public class HashMaps
{
	public static void main(String[]args)
	{
		Map<Integer,String> map = new HashMap<>();
		map.put(1,"Ishwar");
		map.put(2,"Hello");
		map.put(3,"Map");
		map.put(4,"Java");
		map.put(4,"Kill");
		map.put(5,"Hate");
		map.put(6,"Bhay");
		map.put(7,"Gaurav");
		map.put(4,"Java");
		map.put(8,"Tiwari");
		System.out.println(map);
	}
}