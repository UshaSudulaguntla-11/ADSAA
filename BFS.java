import java.util.*;;
class BFS{
    private int vertices;
    private int[][] adjMatrix;
    BFS(int v){
        vertices=v;
        adjMatrix=new int[v][v];
    }
 void addEdge(int u,int v){
        adjMatrix[u][v]=1;
        adjMatrix[v][u]=1;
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
            for(int i=0;i<vertices;i++){
                if(adjMatrix[current][i]==1&&!visited[i]){
                    visited[i]=true;
                    queue.add(i);
                }
            }
       
        }
    }
        public static void main(String[] args){
            Scanner sc=new Scanner(System.in);
            System.out.println("Enter number of vertices:");
            int v=sc.nextInt();
            BFS g=new BFS(v);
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