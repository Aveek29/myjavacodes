import java.util.ArrayList;


public class Graph4 {
    
    static class Edge{
        
        int src;
        int dest;
        int weight;
        public Edge(int src,int dest,int wt){
            this.src=src;
            this.dest=dest;
            this.weight=wt;
        }
        

        
    }
    static void createGraph(ArrayList<Edge> graph[] ){
        for(int i=0;i<4;i++){
            
            graph[i]=new ArrayList<>();


          
        }
        graph[0].add(new Edge(0,2,2));

        graph[1].add(new Edge(1,2,10));

        graph[1].add(new Edge(1,3,0));

        graph[2].add(new Edge(2,0,2));

        graph[2].add(new Edge(2,1,10));

        graph[2].add(new Edge(2,3,-1));

        graph[3].add(new Edge(3,1,0));

        graph[3].add(new Edge(3,2,-1));
       

    }
    
    
    
    
    
    
    
    
    
    
    

    


    
    static void mDfsSearch(ArrayList<Edge> graph[],int curr,boolean visited[],int target,String path){
        
        
        
        
        if(curr==target){
            System.out.println(path+" "); 
            return ;
        }
        visited[curr]=true;
        for(int i=0;i<graph[curr].size();i++){
            Edge e=graph[curr].get(i);
             int neighbour=e.dest;
            if((!(visited[neighbour]))){
              
                mDfsSearch(graph, neighbour, visited, target, path+" "+neighbour);
                
                
                
            }
        }
        visited[curr]=false;


    }

    public static void main(String[] args) {
        int V=4;
        @SuppressWarnings("unchecked")
        
        ArrayList<Edge> graph[]= new ArrayList [V];
        
        createGraph(graph);
        
        for(int i=0;i<graph[2].size();i++){
            Edge e=graph[2].get(i);
            System.out.println("NEIGHBOUR OF ->  " + e.src  + " WITH WEIGHT ->  "+  e.weight  +" -> "+  e.dest);
            

        }
        System.out.println(" ---->>>> XXXXX --->>>    ");
        int src=0;
        int target=1;
        System.out.println("POSSIBLE PATHS ARE ->>>> ");
        mDfsSearch(graph, src, new boolean[V], target, "0");

        
       
      }
      
        
        

    
    
}
    


