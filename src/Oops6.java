

class Shape {
    public void areaP(){
        System.out.println("DISPLAY AREA = ");

    }
Shape(){

    }

}

class Triangle extends Shape {
    public void areaP(int b,int h){
        System.out.println(0.5*b*h);
    }


Triangle(){

}
}
public class Oops6 {
    public static void main(String[] args) {
        Triangle t1=new Triangle();
        t1.areaP();
        t1.areaP(4,6);
        
    }
    
}

