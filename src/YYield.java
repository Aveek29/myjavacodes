public class YYield {
    public static void main(String[] args) {
    
    
    
    
    
    
    
    

    int choice =2;
        String ans=switch(choice){
            case 1-> { yield "SUNDAY";}
            case 2->{yield "MONDAY";}
            default->{ yield "INVALID";}
        };
        System.out.println(ans);
    }



      

    }


    

