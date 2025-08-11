public class Copyc
{
 int emp_id;
 String name;
 int sal;

public Copyc(int id,String nam,int sala)//parametric constructer
{
emp_id=id;
name=nam;
sal=sala;
System.out.println("id:"+ emp_id+"name:"+ name+"salary:"+ sal);
}

public Copyc(Copyc obj)//with help of first object
{
 emp_id=obj.emp_id;
 name=obj.name;
 sal=obj.sal;

 System.out.println("id: "+ emp_id +"name: "+ name  +"salary: "+ sal );
}

public static void main(String[] args)
{

Copyc e=new Copyc(100,"radha",560000);
Copyc e1=new Copyc(e);

}
}