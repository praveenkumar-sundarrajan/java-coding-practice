interface payment
{
    public void pay();
}
class upi implements payment
{
    public void pay()
    {
        System.out.print("this is upi");
    }
}
class credit implements payment
{
    public void pay()
    {
        System.out.print("this is credited");
    }
}
public class Main
{
	public static void main(String[] args) {
	payment s= new credit();
	s.pay();
	payment d= new upi();
	d.pay();
	}
}
