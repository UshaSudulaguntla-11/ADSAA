import java.util.Scanner;
public class Dijkstra{
    static final int INF=999;
    private static int  finMin(int[] dist,boolean[] S,int n){
        int minIndex=-1,min=INF;
        for(int i=0;i<n;i++){
            if(!S[i]&&dist[i]<min){
                minIndex=i;
                min=dist[i];
            }
        }
        return minIndex;
    }
    public static void shortestPaths(int v,int[][]cost,int[] dist,int n){
        boolean[] S=new boolean[n];
        for(int i=0;i<n;i++){
            dist[i]=cost[v][i];
        }
        S[v]=true;
        for(int num=1;num<n;num++){
            int u=finMin(dist,S,n);
            if(u==-1)break;
            S[u]=true;
            for(int w=0;w<n;w++){
                if(!S[w]&&dist[u]+cost[u][w]<dist[w]){
                    dist[w]=dist[u]+cost[u][w];
                }
            }
        }
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number of vertices:");
        int n=sc.nextInt();
        int[][] cost=new int[n][n];
        System.out.println("Enter cost matrix:");
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                cost[i][j]=sc.nextInt();
            }
        }
        System.out.println("Enter source vertex:");
        int source=sc.nextInt();
        int[] dist=new int[n];
        shortestPaths(source,cost,dist,n);
        System.out.println("Shortest distance from source:"+source+":");
        for(int i=0;i<n;i++){
            System.out.println("Vertex"+i+":"+(dist[i]==INF?"INF":dist[i]));
        }
    }
}