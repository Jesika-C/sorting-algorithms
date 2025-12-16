
public class InsertionSort {

    static long startTime;
    static long endTime;
    static double totalTime;

    static void insertionSort(int[] arr){

        startTime = System.nanoTime();

        int key;
        int i;

        for(int j = 1; j < arr.length; j++){
            key = arr[j];
            arr[j] = arr[j-1];
            i = j - 1;
            while(i >= 0 && arr[i] > key){
                arr[i+1] = arr[i];
                i = i - 1;
            }
            arr[i+1] = key;
        }

        endTime = System.nanoTime();

    } // end of insertionSort

    static void printTime(){
        totalTime = (endTime - startTime) / 1000000000.0;
        System.out.printf("   Time: %.6fs\n", totalTime);
    } // end of printTime

} // end of class
