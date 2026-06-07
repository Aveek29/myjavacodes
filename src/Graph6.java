import java.util.ArrayList;

public class Graph6 {
    static class Edge{
        
        int src;
        int dest;
        public Edge(int src,int dest){
            this.src=src;
            this.dest=dest;
        }
        

        
    }
    static void createGraph(ArrayList<Edge> graph[] ){
        for(int i=0;i<4;i++){
            
            graph[i]=new ArrayList<>();


          
        }
        
        graph[0].add(new Edge(0,2));

        graph[1].add(new Edge(1,0));

        graph[2].add(new Edge(2,3));

        graph[3].add(new Edge(3,0));

        
       

    }
    
    static boolean isCycleDirected(ArrayList<Edge> graph[],boolean visited[],int curr,boolean rec[]){
        
        visited[curr]=true;
        rec[curr]=true;
        for(int i=0;i<graph[curr].size();i++){
            Edge e=graph[curr].get(i);
            if(rec[e.dest]==true){
                return true;
            }
            else if(!(visited[e.dest])){
                if(isCycleDirected(graph, visited, e.dest, rec)){
                    return true;
                }
            }
        }
        rec[curr]=false;
        return false;

    }
    public static void main(String[] args) {
        int V=4;
        @SuppressWarnings("unchecked")
        
        ArrayList<Edge> graph[]= new ArrayList [V];
        
        createGraph(graph);
        
        for(int i=0;i<graph[2].size();i++){
            Edge e=graph[2].get(i);
            System.out.println("NEIGHBOURS OF " + e.src +"-> "+  e.dest);

        }
        
        
        boolean vis[]=new boolean[V];
        boolean recStack[]=new boolean[V];
        for(int i=0;i<V;i++) {
            if(!vis[i]){
            boolean res=isCycleDirected(graph, vis, i, recStack);
            if(res){
                System.out.println(res);
                break;
            }
            }
        }
    
    }
    
}


