import java.util.*;;
class DFS{
    private int n;
    private int[][] adjMatrix;
    boolean[] visited;
    DFS(int n){
        this.n=n;
        adjMatrix=new int[n][n];
        visited=new boolean[n];
    }
 void addEdge(int u,int v){
        adjMatrix[u][v]=1;
        adjMatrix[v][u]=1;
    }
    void DFT(int vertex){
        visited[vertex]=true;
        System.out.print(vertex+" ");
        for(int i=0;i<n;i++){
            if(adjMatrix[vertex][i]==1&&!visited[i]){
                DFT(i);
            }
        }
    }
        public static void main(String[] args){
            Scanner sc=new Scanner(System.in);
            System.out.println("Enter number of vertices:");
            int n=sc.nextInt();
            DFS g=new DFS(n);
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