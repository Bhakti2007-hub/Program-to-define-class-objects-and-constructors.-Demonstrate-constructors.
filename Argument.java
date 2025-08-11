public class Argument
{
	int roll;
	String name;
	Argument()
	{
		roll=16;
		name="Bhakti";	
	}
	public static void main(String args[])
	{
		Argument a=new Argument();
		System.out.println("name "+a.name+" Roll no "+a.roll);
	}
	
}