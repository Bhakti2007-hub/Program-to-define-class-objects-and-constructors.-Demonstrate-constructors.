class Paramaterise
{
	int id;
	String name;
	Paramaterise(int i,String n)
	{
		id=i;
		name=n;

	}
	void display()
	{
		System.out.println(id+" "+name);
	}
	public static void main(String args[])
	{
		Paramaterise s1=new Paramaterise(111, "Bhakti");
		s1.display();
	}
} 

