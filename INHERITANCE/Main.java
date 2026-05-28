import java.util.*;
class appa{
    void name()
    {
        System.out.println("this is my dad");
    }
}

class me extends appa
{ 
    void don()
    {
        System.out.println("this is me ");
    }
  
}

public class Main {
    public static void main(String[] args) {
       me s = new me();
        s.name();
        s.don(); // John
    }
}
