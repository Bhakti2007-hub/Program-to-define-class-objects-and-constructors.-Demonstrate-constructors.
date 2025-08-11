import java.util.*;
public class Overridding
{
	int roll;
	String name;
	int marks;
	
	public Overridding()
	{
		roll=16;
		name="Bhakti";
		marks=93;
		
		System.out.println("Roll Number "+roll+" Name"+name+ " Marks"+marks);
	}
	public Overridding(int r)
	{
		int roll=r;
		System.out.println("Roll Number "+roll);
		
	}
	public Overridding(int r, String n)
	{
		int roll=r;
		String name=n;
		System.out.println("Roll Number "+roll+" Name"+name);
	}
	public Overridding(int r,String n, int m)
	{
		int roll=r;
		String name=n;
		int marks=m;
		System.out.println("Roll Number "+roll+" Name"+name+ " Marks"+marks);

	}
	
	public static void main(String args[])
	{
		Overridding o1=new Overridding();
		Overridding o2=new Overridding(1);
		Overridding o3=new Overridding(1,"Siddhi");
		Overridding o4=new Overridding(22,"Swaraj",99);
		
	}



}