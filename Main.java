class Parent {
    public void SayHello() {
        System.out.println("Hello from Parent");
    }
}

class Child extends Parent {
    @Override
    public void SayHello() {
        System.out.println("Hello from Child");
    }
}

class Main
{
    public static void main(String[] args)
    {
        Parent Parent1 = new Child(); // For Calling Hello from Child
        Parent Parent2 = new Parent(); // For Calling Hello from Parent
        Parent1.SayHello();
        Parent2.SayHello();
    }
}