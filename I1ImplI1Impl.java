interface I1{
    void f1(); // public abstract void f1()
    public void f2(); // public abstract void f2();
}


class I1Impl implements I1{
    public void f1(){
        System.out.println("f1() method");
    }
    public void f2(){
        System.out.println("f2() method");
    }

    public static void main(String[] args){
        I1 i1=new I1();
    }
}