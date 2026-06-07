
import java.util.ArrayList;
import java.util.Stack;

public class Graph7 {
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
        graph[2].add(new Edge(2,3));

        graph[3].add(new Edge(3,1));

        graph[4].add(new Edge(4,0));

        graph[4].add(new Edge(4,1));

        graph[5].add(new Edge(5,0));

        graph[5].add(new Edge(5,2));

       

    }
    
    static void topSortUtil(ArrayList<Edge> graph[],boolean visited[],int curr,Stack<Integer> s1){
        visited[curr]=true;
        for(int i=0;i<graph[curr].size();i++){
            Edge e=graph[curr].get(i);
            if(!(visited[e.dest])){
                topSortUtil(graph, visited, e.dest, s1);
            }
        }
        s1.push(curr);

    }
    
    static void topSort(ArrayList<Edge> graph[],int V){
        boolean visited[]=new boolean[V];
        Stack<Integer> s1=new Stack<>();
        for(int i=0;i<V;i++){
            if(!(visited[i])){
               
             topSortUtil(graph, visited, i, s1);

            }
        }
        while(!(s1.isEmpty())){
            System.out.print(s1.pop()+" ");
        }
        System.out.println();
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
        System.out.println("TOP SORT->> ");
        topSort(graph, V);
       
     
    }
    
}
