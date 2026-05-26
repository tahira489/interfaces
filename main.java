interface MyInterface {
    public void Method1();
    public void Method2();
}
class main implements MyInterface {
    public void Method1() {
        System.out.println("Method1 implementation");
    }
    
    public void Method2() {
        System.out.println("Method2 implementation");
    }
    public static void main(String args[]) {
        main obj = new main();
        obj.Method1();
        obj.Method2();
    }
}