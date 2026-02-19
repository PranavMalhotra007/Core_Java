import java.util.*;
class Sets
{
public static void main(String[]args)
{
HashSet h = new HashSet();
h.add("Raj");
h.add("Mandira");
h.add("Prachi");
h.add("Khushi");
h.add("Tanmay");
h.add("Tanmay");
h.add(null);
h.add(5);
h.add(5);
h.add(100);
System.out.println(h);
//LinkedHashSet s1 = new LinkedHashSet(h);
}
}
