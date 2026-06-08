import java.util.*;;
class BFS1{
    private int vertices;
    private LinkedList<Integer>[] adjList;
    BFS1(int v){
        vertices=v;
        @SuppressWarnings("unchecked")
        adjList=new LinkedList[v];
        for(int i=0;i<v;i++){
            adjList[i]=new LinkedList<>();
        }
    }
 void addEdge(int u,int v){
        adjList[u].add(v);
        adjList[v].add(v);
    }
    void BFT(int startVertex){
        boolean[] visited=new boolean[vertices];
        Queue<Integer>queue=new LinkedList<>();
        visited[startVertex]=true;
        queue.add(startVertex);
        System.out.println("Breadth First Traversal:");
        while(!queue.isEmpty()){
            int current=queue.poll();
            System.out.println(current+" ");
            for(int neighbor:adjList[current]){
                if(!visited[neighbor]){
                    visited[neighbor]=true;
                    queue.add(neighbor);
                }
            }
       
        }
    }
        public static void main(String[] args){
            Scanner sc=new Scanner(System.in);
            System.out.println("Enter number of vertices:");
            int v=sc.nextInt();
            BFS1 g=new BFS1(v);
            System.out.println("Enter number of edges:");
            int e=sc.nextInt();
            System.out.println("Enter edges:");
            for(int i=0;i<e;i++){
                int u=sc.nextInt();
                int j=sc.nextInt();
                g.addEdge(u,j);
            }
            System.out.println("Enter start vertex:");
            int start=sc.nextInt();
            g.BFT(start);
        }
}