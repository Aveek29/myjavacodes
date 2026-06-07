abstract class Diamond1<T>{
    abstract T add(T a,T b);

}
public class Diamondop {
    public static void main(String[] args) {
        Diamond1<Integer> obj=new Diamond1<>(){
            @Override
            Integer add(Integer a,Integer b){
            return a+b;
            }
            
        };
      
        System.out.println(obj.add(10,15));
        
    }
    
}
