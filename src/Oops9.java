
class Demo122{
    public String first_name;
    String s_surname;
    
    private  String pass;
    
    
    public String getPassword(){

       return (this.pass);
    

}
public void setPassword(String pass1){
    this.pass=pass1;
    
}
Demo122(){
    
}
}
public class Oops9 {
    public static void main(String[] args) {
        System.out.println("PROCESS INITIATED-->>");
        Demo122 n1=new Demo122();
        n1.first_name="TOT ";
        n1.s_surname="SEN";
        System.out.println(n1.first_name);
        System.out.println(n1.s_surname);
        n1.setPassword("kh@140205");
        System.out.println(n1.getPassword());
        System.out.println("PROCESS COMPLETED-->>");

        
    }
    
    
}
