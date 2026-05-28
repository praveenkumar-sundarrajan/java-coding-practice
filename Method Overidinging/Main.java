import java.util.*;
class Animal
{
    static void makeSound()
    {
       System.out.println("meow");
    }
}
class Cat extends Animal
{
    static void makeSound()
    {
        System.out.println("bow bow");
    }
}
public class Main
{
	public static void main(String[] args) {
	
	Cat.makeSound();
	Animal.makeSound();
	}
}
