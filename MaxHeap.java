class MaxHeap{
    int[] arr;
    int maxSize;
    int heapSize;
    MaxHeap(int maxSize){
        this.maxSize=maxSize;
        this.arr=new int[maxSize];
        heapSize=0;
    }
    int parent(int i){
        return (i-1)/2;
    }
    int lChild(int i){
        return 2*i+1;
    }
    int rChild(int i){
        return 2*i+2;
    }
    public void MaxHeapify(int i){
        int l=lChild(i);
        int r=rChild(i);
        int largest=i;
        if(l>largest&&arr[l]>arr[i]){
            largest=l;
        }
        if(r>largest&&arr[r]>arr[largest]){
            largest=r;
        }
        if(largest!=i){
            int temp=arr[i];
            arr[i]=arr[largest];
            arr[largest]=temp;
            MaxHeapify(largest);
        }
    }
    public void removeMax(){
        if(heapSize==0){
            System.out.println("No");
        }
        if(heapSize==1){
            heapSize--;
        }
        else{
            arr[0]=arr[heapSize-1];
            heapSize--;
            MaxHeapify(0);
        }
    }
    public int getMax(){
        return arr[0];
    }
    public int curSize(){
        return heapSize;
    }
    public void insertKey(int x){
        if(heapSize==maxSize){
            System.out.println("No");
            return;
        }
        int i=heapSize;
        arr[i]=x;
        heapSize++;
        if(arr[i]!=0&&arr[parent(i)]<arr[i]){
            int temp=arr[i];
            arr[i]=arr[parent(i)];
            arr[parent(i)]=temp;
            i=parent(i);
        }
    }
    public void display(){
        System.out.println("Heap Elememts:");
        for(int i=0;i<heapSize;i++){
            System.out.print(arr[i]+" ");
        }
    }
    public static void main(String[] args){
        MaxHeap h=new MaxHeap(15);
        int[] elements={10,23,45,67,26};
        for(int e:elements){
            h.insertKey(e);
        }
        h.display();
        h.curSize();
        h.removeMax();
        h.curSize();
        h.getMax();
        h.display();
    }
}