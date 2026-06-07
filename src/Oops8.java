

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

class Equilateraltriangle extends Shape{
    public void  areaP(String area){
        System.out.println(area);

    }

}
public class Oops8 {
    public static void main(String[] args) {
         myjavapackage.Demo.main(args);
         myjavapackage.Demo.main(args);
       
    

        Triangle t1=new Triangle();
        t1.areaP();
        t1.areaP(4,6);
        Equilateraltriangle t2=new Equilateraltriangle();
        t2.areaP("12");
        
    }
}



    



