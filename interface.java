interface:
=====================
1)100% pure abstract class is called interface
2)inside interface we can have only abstract methods, but from java 8 onwards we can have default
and static methods
3)inside interface we can specify the rules
4)inside interface we cannot take constructor
5)we cannot create object for interface
6)inside interface we can take main methods
7)child classes are responsible to provide implementation for interface abstract methods
8)child class must use implements keyword in order to implement an interface

interface I1{
    void f1(); // public abstract void f1()
    void f2();
    default void f3(){

    }
    static void f4(){

    }
}

class Demo1 implements I1{
   public void f1(){

    }
    public void f2(){

    }
}