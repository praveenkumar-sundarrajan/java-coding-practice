interface A 
{
    public abstract void don();
}
interface B {  
    private void helper() {  
        System.out.println("Private method");  
    }  

    default void show() {  
        helper();  
    }  
}
interface C
{
    public void kan();
}
class D implements A,B,C
{
    public void don()
    {
        System.out.println("this is a");
    }
    public void kan()
    {
        System.out.println("this is b");
    }
}
public class Main
{
	public static void main(String[] args) {
		D obj1 = new D();
        B b = new D();
        b.show();
        obj1.don();
        obj1.kan();
	}
}
