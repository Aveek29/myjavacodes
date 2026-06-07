import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class Graph2 {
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
     static void bfs(ArrayList<Edge> graph[],int start,boolean visited[]){
        Queue<Integer> q1=new LinkedList<>();
       
      
          
        q1.add(start);
        
        while(!(q1.isEmpty())){
            
            int curr=q1.remove();
            if(visited[curr]==false){
            
            System.out.print(curr +" ");
            
            visited[curr]=true;
            
            for(int i=0;i<graph[curr].size();i++){
                
                
                int currneighbour=graph[curr].get(i).dest;
                if(!visited[currneighbour]){
                    q1.add(currneighbour);
                }
            }

        }

        }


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
        
        boolean visited[]=new boolean[V];  
        for(int i=0;i<V;i++){
            if(visited[i]==false){
                bfs(graph,i,visited);
            }

        }
       
      }
        
        

    
    }
    


