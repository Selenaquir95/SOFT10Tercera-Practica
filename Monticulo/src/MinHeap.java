import java.util.ArrayList;

public class MinHeap {
    private ArrayList<Integer> heap;
    public MinHeap(){
        heap = new ArrayList<>();
    }

    public ArrayList<Integer> getHeap() {
        return heap;
    }

    private int parent(int i) {return (i - 1)/2; }
    private int hijoIzq(int i) {return 2 * i + 1; }
    private int hijoDer(int i) {return 2 * i + 2;}

    private void swap(int i, int j) {
        int temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }

    public void insertar(int valor) {
        heap.add(valor);
        int index = heap.size() - 1;
        while (index > 0 && heap.get(parent(index)) > heap.get(index)) {
            swap(index, parent(index));
            index = parent(index);
        }
    }

    public int eliminarMin() {
        if (heap.isEmpty()){
            throw new RuntimeException("Heap vacio.");
        }
        int min = heap.get(0);
        heap.set(0, heap.get(heap.size() - 1));
        heap.remove(heap.size() - 1);

        downHeapify(0);

        return min;
    }

    private void downHeapify(int i){
        int menor = i;
        int izq = hijoIzq(i);
        int der = hijoDer(i);

        if (izq < heap.size() && heap.get(izq) < heap.get(menor)) {
            menor = izq;
        }
        if (der < heap.size() && heap.get(der) < heap.get(menor)) {
            menor = der;
        }
        if (menor != i){
            swap(i,menor);
            downHeapify(menor);
        }
    }

    private void upHeapify(ArrayList<Integer> heap, int i, int i1){
        while (i < 0 && this.heap.get(i) < this.heap.get(parent(i))) {
            swap(i, parent(i));
            i = parent(i);
        }
    }

    void heapify(ArrayList<Integer> lista) {
        this.heap = lista;

        for (int i = (heap.size() / 2) - 1; i >= 0; i--) {
            downHeapify(i);
        }
    }

    public int peek() {
        if (heap.isEmpty()) {
            throw new RuntimeException("El heap esta vacio.");
        }
        return heap.get(0);
    }
}
