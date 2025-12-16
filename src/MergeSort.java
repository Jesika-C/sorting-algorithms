
public class MergeSort {

    static long startTime;
    static long endTime;
    static double totalTime;

    static void mergeSort(int[] arr, int p, int r){
        startTime = System.nanoTime();
        int q;
        if(p < r) {
            q = (p + r) / 2;
            mergeSort(arr, p, q);
            mergeSort(arr, q+1, r);
            merge(arr, p, q, r);
        }

        endTime = System.nanoTime();
    } // end of mergeSort

    static void merge(int[] arr, int p, int q, int r){
        int n1 = q - p + 1;
        int n2 = r - q;
        int[] L = new int[n1 + 1]; // create left array
        int[] R = new int[n2 + 1]; // create right array

        // fill left array
        for(int i = 0; i < L.length-1; i++){
            L[i] = arr[p + i];
        }

        // fills right array
        for(int j = 0, i = 1; j < R.length-1; j++, i++){
            R[j] = arr[q + i];
        }
        // Data at end of array is set to double infinity cast to an int
        double infinity = Double.POSITIVE_INFINITY;
        L[L.length-1] = (int) infinity;
        R[R.length-1] = (int) infinity;
        int i = 0;
        int j = 0;
        for(int k = p; k <= r; k++){ // data is compared then be placed back in original array
            if(L[i] <= R[j]){
                arr[k] = L[i];
                i = i + 1;
            }
            else{
                arr[k] = R[j];
                j = j + 1;
            }
        }

    } // end of merge

    static void printTime(){
        totalTime = (endTime - startTime) / 1000000000.0;
        System.out.printf("   Time: %.6fs\n", totalTime);
    } // end of printTime

} // end of class
