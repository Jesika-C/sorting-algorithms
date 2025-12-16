public class Heapsort {

    static long startTime;
    static long endTime;
    static double totalTime;

    static void heapSort(int[] arr){
        startTime = System.nanoTime();
        int temp;
        int heapSize = arr.length-1; // heapsize minus one so no array out of bounds error occurs
        buildMaxHeap(arr, heapSize); // calls build-max-heap
        for(int i = heapSize; i >= 1; i--){
            // Swap element i with the first element
            temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;
            heapSize -= 1;
            maxHeapify(arr, 0, heapSize); // call max heapify repeatedly till loop finishes
        }

        endTime = System.nanoTime();

    } // end of heapSort

    static void buildMaxHeap(int[] arr, int heapSize){

        for(int i = heapSize/2; i >= 0; i--){
            maxHeapify(arr, i, heapSize);
        }

    } // end of buildMaxHeap

    static void maxHeapify(int[] arr, int i, int heapSize){
        int l = 2 * i + 1;
        int r = 2 * i +2;
        int temp;
        int largest;

        if(l <= heapSize && arr[l] > arr[i]){
            largest = l;
        }
        else{
            largest = i;
        }
        if(r <= heapSize && arr[r] > arr[largest]){
            largest = r;
        }
        if(largest != i){ // swaps the largest element with arr[i] and calls maxHeapify again
            temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;
            maxHeapify(arr, largest, heapSize);
        }
    } // end of maxHeapify

    static void printTime(){
        totalTime = (endTime - startTime) / 1000000000.0;
        System.out.printf("   Time: %.6fs\n", totalTime);
    } // end of printTime

} // end of class
