package methodStudy;

import javax.xml.namespace.QName;

public class Demo {
    public static void main(String[] args) {
        Demo demo = new Demo();
        demo.multi("Dev", 99);
        demo.multi("Gade", 66);


    }

    public void multi(String name, int marks) {
        System.out.println("His name is " + name);
        System.out.println("His marks are" + marks);

    }

    public void multi(int marks, String name)

    {
        System.out.println("Name is " +marks);
        System.out.println("Marks are " +name);


    }
}
