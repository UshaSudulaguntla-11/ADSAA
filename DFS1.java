import java.util.*;;
class DFS1{
    private int vertices;
    LinkedList<Integer>[] adjList;
    boolean[] visited;
    @SuppressWarnings("unchecked")
    DFS1(int v){
        vertices=v;
        adjList=new LinkedList[v];
        visited=new boolean[v];
        for(int i=0;i<v;i++){
            adjList[i]=new LinkedList<>();
        }
    }
 void addEdge(int u,int v){
        adjList[u].add(v);
        adjList[v].add(u);
    }
    void DFT(int vertex){
        visited[vertex]=true;
        System.out.print(vertex+" ");
        for(int neighbor:adjList[vertex]){
            if(!visited[neighbor]){
                DFT(neighbor);
            }
        }
    }
        public static void main(String[] args){
            Scanner sc=new Scanner(System.in);
            System.out.println("Enter number of vertices:");
            int v=sc.nextInt();
            DFS1 g=new DFS1(v);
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
            g.DFT(start);
        }
}