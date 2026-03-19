package two;
import one.Sub;
import one.Base;
public class Test3{
    public static void main(String args[]){
        Diff d = new Diff();
        Sub s = new Sub();
        System.out.println("Value of x is : "+s.x);
        s.setX(30);
        System.out.println("Value of x is : "+s.x);

        System.out.println("Value of y is : "+s.y);
        s.setY(20);
        System.out.println("Value of y is : "+s.y);

        System.out.println("Value of z is : "+s.z);
        s.setZ(30);
        System.out.println("Value of z is : "+s.z);
        System.out.println("Value of z is : "+d.getZZZ());

        System.out.println("Value of a is : "+s.a);
        s.setA(20);
        System.out.println("Value of a is : "+s.a);
    }
}

