import java.util.ArrayList;




public class Graph12{
    static class Edge{
        
        int src;
        int dest;
        public Edge(int src,int dest){
            this.src=src;
            this.dest=dest;
        }
        

        
    }
    static void dfsTarjan(ArrayList<Edge> graph[],int low[],int dst[],int curr,boolean vis[],int time,int paren){
        vis[curr]=true;
        low[curr]=dst[curr]=++time;
        for(int i=0;i<graph[curr].size();i++){
            Edge e=graph[curr].get(i);
            
            
            if(e.dest==paren){
                continue;
            }
            
            else if(!vis[e.dest]){
                
                dfsTarjan(graph, low, dst,e.dest, vis, time,curr);
                
                low[curr]=Math.min(low[curr],low[e.dest]);
                
                if(dst[curr] < low[e.dest]){
                    System.out.println("BRIDGE IS :  " +curr +"-------" +e.dest);
                }

            }
            
            
             low[curr]=Math.min(low[curr],dst[e.dest]); 

        }

    }
    static void getBridge(ArrayList<Edge> graph[],int V){
        int low[]=new int[V];
        int dst[]=new int[V];
        int time=0;
        boolean vis[]=new boolean[V];
        for(int i=0;i<V;i++){
            if(!vis[i]){
                dfsTarjan(graph,low,dst,i,vis,time,-1);
            }
        }
    }
    static void createGraph(ArrayList<Edge> graph[] ){
        for(int i=0;i<graph.length;i++){
            
            graph[i]=new ArrayList<>();


          
        }
        graph[0].add(new Edge(0,1));

        graph[0].add(new Edge(0,2));

        graph[0].add(new Edge(0,3));

        graph[1].add(new Edge(1,0));

        graph[1].add(new Edge(1,2));

        graph[2].add(new Edge(2,0));

        graph[2].add(new Edge(2,1));

        graph[3].add(new Edge(3,0));
        graph[3].add(new Edge(3,4));

        graph[3].add(new Edge(3,5));

        graph[4].add(new Edge(4,3));

        graph[4].add(new Edge(4,5));

        graph[5].add(new Edge(5,3));

        graph[5].add(new Edge(5,4));

        

    }
    public static void main(String[] args) {
        int V=6;
        @SuppressWarnings("unchecked")
        
        ArrayList<Edge> graph[]= new ArrayList [V];
        
        createGraph(graph);
        
        for(int i=0;i<graph[2].size();i++){
            Edge e=graph[2].get(i);
            System.out.println("NEIGHBOURS OF " + e.src +"-> "+  e.dest);

        }
        
        getBridge(graph, V);
        
    
    }
    
}

