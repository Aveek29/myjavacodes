import java.util.ArrayList;


public class Graph13 {
    static class Edge{
        
        int src;
        int dest;
        public Edge(int src,int dest){
            this.src=src;
            this.dest=dest;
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

       
        graph[4].add(new Edge(4,3));

       
       

    }
    
    @SuppressWarnings("UnnecessaryContinue")
    static void dfsTarjansAp(ArrayList<Edge> graph[],int curr,int paren,int dst[],int low[],int time,boolean vis[],boolean artP[]){
        vis[curr]=true;
        dst[curr]=low[curr]=++time;
        int children=0;
        
        for(int i=0;i<graph[curr].size();i++){
            Edge e=graph[curr].get(i);
            
            
            if(e.dest==paren){
                continue ;
            }
            
            else if (vis[e.dest]) {
                low[curr]=Math.min(low[curr], dst[e.dest]);
                
            }
            
            else{
                
                dfsTarjansAp(graph, e.dest, curr, dst, low, time, vis, artP);
                
                low[curr]=Math.min(low[curr], low[e.dest]);
                
                if( paren!=-1 && low[curr] <= low[e.dest]){
                    artP[curr]=true;
                    
                    children ++; 
                    
                }
            }
            
        }
        
        
        if(paren==-1   &&  children  > 1){

            artP[curr]=true;
        }

    }

    
    static void getAp(ArrayList<Edge> graph[],int V){
        
        int dst[]=new int[V];
        int low[]=new int[V];
        int time=0;
        boolean vis[]=new boolean[V];
        boolean artP[]=new boolean[V];
        for(int i=0;i<V;i++){
            if(!(vis[i])){
                dfsTarjansAp(graph,i,-1,dst,low,time,vis,artP);
                                                              
            }
        }
        
        for(int i=0;i<V;i++){
            if(artP[i]){
              System.out.println("ARTICULATION POINT :==>> " +"---<<<<< "+ i +" >>>>>--- ");
              
            } 

        }
    }







    



    public static void main(String[] args) {
        int V=5;
        @SuppressWarnings("unchecked")
        
        ArrayList<Edge> graph[]= new ArrayList [V];
        
        createGraph(graph);


        









        
        for(int i=0;i<graph[2].size();i++){
            Edge e=graph[2].get(i);
            System.out.println("NEIGHBOURS OF " + e.src +"-> "+  e.dest);

        }
        
        getAp(graph, V);






    
        
    }
    
}
