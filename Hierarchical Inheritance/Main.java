import java.util.*;
class Mobile
{
    void call()
    {
        System.out.println("calling....");
    }
}
class android extends Mobile
{
    void playstore()
    {
        System.out.println("this is playstore");
    }
}
class iphone extends Mobile
{
     void appstore()
     {
        System.out.println("apps");
     }
}
public class Main
{
	public static void main(String[] args) {
	iphone i = new iphone();
	i.appstore();
	i.call();

	android a = new android();
	a.playstore();
	a.call();
	
	}
}
