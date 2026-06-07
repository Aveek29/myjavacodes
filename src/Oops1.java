 


class Pen{
        String color;
        String  type;
        
        public void writeFunction(){
            System.out.println("WRITE ");
        }
        public void  printColor(){
            System.out.println(this.color);
        }
        public void typeFunction(){
            System.out.println(this.type);
        }
        
        
        

    }
public class Oops1{    
    
        

    public static void main(String[] args) {
        
       
        Pen pen1=new Pen();
        Pen pen2=new Pen();
        
        
        
        pen1.color="BLUE";
        pen2.color="BLACK";
        
        pen1.type="BALL PEN";
        pen2.type="Royal Blue";
        
        
        
        pen1.printColor();
        pen2.printColor();
        
        pen1.writeFunction();
        pen2.writeFunction();
        
        pen1.typeFunction();
        pen2.typeFunction();
        
        

        }
        
             
}



    
    
 

