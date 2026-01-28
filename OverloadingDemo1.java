class OverloadingDemo1  {  

  
    OverloadingDemo1(){  
        System.out.println("Constructor called");  
    }

    OverloadingDemo1(int a){  
        System.out.println("Constructor with int arg called: " + a);  
    }
    OverloadingDemo1(int a){  
        System.out.println("Constructor with int arg called: " + a);  
    }
    void sum(int a, int b) {  
        System.out.println("int arg method called");  
        System.out.println("Sum: " + (a + b));  
    }  
    void sum(double a, double b) {  
        System.out.println("double arg method called");  
        System.out.println("Sum: " + (a + b));  
    }  
    public static void main(String args[]) {  
        OverloadingDemo1 obj = new OverloadingDemo1();  
        obj.sum(10, 20);  // calls the method with int arguments  
        obj.sum(10.5, 20.5);  // calls the method with double arguments  
    }

}