import java.util.Random;

public class RandomizedQuicksort {

    // create variables for showing elapsed time
    static long startTime;
    static long endTime;
    static double totalTime;

    // sorts data
    static void randomizedQuicksort(int[] arr, int p, int r){

        startTime = System.nanoTime(); // store start time for algorithm

        int q;
        if (p < r){
            q = randomizedPartition(arr, p, r);
            randomizedQuicksort(arr, p, q-1);
            randomizedQuicksort(arr, q+1, r);
        }

        endTime = System.nanoTime(); // store end time of algorithm

    } // end of randomizedQuicksort

    // partitions data set
    static int partition(int[] arr, int p, int r){

        int x = arr[r];
        int i = p-1;
        int temp;

        // sorts data less than x before x and greater than data after
        for(int j = p; j <= r-1; j++){
            if(arr[j] < x){
                i = i + 1;
                temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        temp = arr[i+1];
        arr[i+1] = arr[r];
        arr[r] = temp;

        return i + 1;

    } // end of partition

    // generated randomized partition
    static int randomizedPartition(int[] arr, int p, int r){

        Random num = new Random();
        int i = num.nextInt(p, r); // generates random partition position
        int temp = arr[r];
        arr[r] = arr[i];
        arr[i] = temp;

        return partition(arr, p, r);

    } // end of randomizedPartition

    // calculates total time elapsed to print
    static void printTime(){
        totalTime = (endTime - startTime) / 1000000000.0; // total time calculated
        System.out.printf("   Time: %.7fs\n", totalTime);
    } // end of printTime


} // end of class
