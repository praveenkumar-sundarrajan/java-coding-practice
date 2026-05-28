class Student

{
    String name ="L";
    int marks=23;
    public int show()
    {
        return 10;
    }
}
public class Main
{
	public static void main(String[] args) {
     Student s = new Student();
     System.out.println(s.name);
     System.out.println(s.show());
     
	}
}
