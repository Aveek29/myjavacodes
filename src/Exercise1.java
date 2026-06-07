class A{
    private int a;
    private int b;
    private String abc;
    private String xyz;

    public int getA() {
        return a;
    }

    public void setA(int a) {
        this.a = a;
    }

    public int getB() {
        return b;
    }

    public void setB(int b) {
        this.b = b;
    }

    public String getAbc() {
        return abc;
    }

    public void setAbc(String abc) {
        this.abc = abc;
    }

    public String getXyz() {
        return xyz;
    }

    public void setXyz(String xyz) {
        this.xyz = xyz;
    }
    public A(){
        a=2;
        b=3;
        abc="AVEEK";
        xyz="Dragon";
    }
    
    
}






public class Exercise1 {
    public static void main(String[] args) {
        A a=new A();
       System.out.println( a.getA());
       a.setA(8);
       System.out.println(a.getA());
        
    }
    
}
