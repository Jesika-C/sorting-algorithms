import java.util.Random;

public class Main {

    // Arrays will store elapsed time for algorithm
    static double[] insertionTime = new double[7];
    static double[] mergeTime = new double[7];
    static double[] heapTime = new double[7];
    static double[] quickTime = new double[7];

    // will randomly generate an array based on size given
    static int[] createArray(int size){
        Random num = new Random();
        int num1;
        int[] arr = new int[size];

        for(int i = 0; i < size; i++){
            num1 = num.nextInt(1000,9999); // generates a 4-digit number
            arr[i] = num1; // stores the randomly generated number into array
        }

        return arr;

    } // end of createArray

    // copies arrays that were randomly generated for use on different algorithms
    static int[] copyArray(int[] arr){
        int[] arrcpy = new int[arr.length];
        for(int i = 0; i < arr.length; i++){
            arrcpy[i] = arr[i];
        }

        return arrcpy;

    } // end of copyArray

    // prints the array of unsorted randomly generated values
    static void printGeneratedArray(int[] arr){
        System.out.print("   Data Generated: ");
        for(int i = 0; i < arr.length; i++) {
            System.out.printf("%d ", arr[i]);
        }
        System.out.println();

    } // end of printGeneratedArray

    // prints sorted array
    static void printSortedArray(int[] arr){
        System.out.print("   Sorted Data: ");
        for(int i = 0; i < arr.length; i++) {
            System.out.printf("%d ", arr[i]);
        }
        System.out.println();
    } // end of printSortedArray

    // prints table of time it took to complete each algorithm
    static void printTable(){
        int time = 1;
        System.out.println("\t\t\tInsertion Sort\t\tMerge Sort\t\tHeap Sort\t\tRandomized Quick Sort");
        for(int i = 0; i <= 6; i++){
            System.out.printf("%-15d %-15.6f %-15.6f %-15.6f %-15.7f\n", time *= 10, insertionTime[i], mergeTime[i], heapTime[i], quickTime[i]);
        }
    }

    static void runInsertionSort(int[] arr1, int[] arr2, int[] arr3, int[] arr4, int[] arr5, int[] arr6, int[] arr7){
        System.out.print("Insertion Sort: \n\n");
        int[] arrcpy; // variable used to get unsorted array for each algorithm
        arrcpy = copyArray(arr1);
        System.out.println("1. 10 numbers: ");
        printGeneratedArray(arrcpy);
        InsertionSort.insertionSort(arrcpy);
        printSortedArray(arrcpy);
        InsertionSort.printTime();
        insertionTime[0] = InsertionSort.totalTime; // each of these variables stores time for algorithms completion
        System.out.println("2. 100 numbers: ");
        arrcpy = copyArray(arr2);
        InsertionSort.insertionSort(arrcpy);
        InsertionSort.printTime();
        insertionTime[1] = InsertionSort.totalTime;
        System.out.println("3. 1000 numbers: ");
        arrcpy = copyArray(arr3);
        InsertionSort.insertionSort(arrcpy);
        InsertionSort.printTime();
        insertionTime[2] = InsertionSort.totalTime;
        System.out.println("4. 10000 numbers: ");
        arrcpy = copyArray(arr4);
        InsertionSort.insertionSort(arrcpy);
        InsertionSort.printTime();
        insertionTime[3] = InsertionSort.totalTime;
        System.out.println("5. 100000 numbers: ");
        arrcpy = copyArray(arr5);
        InsertionSort.insertionSort(arrcpy);
        InsertionSort.printTime();
        insertionTime[4] = InsertionSort.totalTime;
//        System.out.println("6. 1000000 numbers: ");
//        arrcpy = copyArray(arr6);
//        InsertionSort.insertionSort(arrcpy);
//        InsertionSort.printTime();
//        insertionTime[5] = InsertionSort.totalTime;
//        System.out.println("7. 10000000 numbers: ");
//        arrcpy = copyArray(arr7);
//        InsertionSort.insertionSort(arrcpy);
//        InsertionSort.printTime();
//        insertionTime[6] = InsertionSort.totalTime;
//        System.out.println();
    }// end of runInsertionSort

    static void runMergeSort(int[] arr1, int[] arr2, int[] arr3, int[] arr4, int[] arr5, int[] arr6, int[] arr7){
        System.out.print("Merge Sort: \n\n");
        int[] arrcpy; // variable used to get unsorted array for each algorithm
        arrcpy = copyArray(arr1);
        System.out.println("1. 10 numbers: ");
        printGeneratedArray(arrcpy);
        MergeSort.mergeSort(arrcpy, 0, arrcpy.length-1);
        printSortedArray(arrcpy);
        MergeSort.printTime();
        mergeTime[0] = MergeSort.totalTime;
        System.out.println("2. 100 numbers: ");
        arrcpy = copyArray(arr2);
        MergeSort.mergeSort(arrcpy, 0, arrcpy.length-1);
        MergeSort.printTime();
        mergeTime[1] = MergeSort.totalTime;
        System.out.println("3. 1000 numbers: ");
        arrcpy = copyArray(arr3);
        MergeSort.mergeSort(arrcpy, 0, arrcpy.length-1);
        MergeSort.printTime();
        mergeTime[2] = MergeSort.totalTime;
        System.out.println("4. 10000 numbers: ");
        arrcpy = copyArray(arr4);
        MergeSort.mergeSort(arrcpy, 0, arrcpy.length-1);
        MergeSort.printTime();
        mergeTime[3] = MergeSort.totalTime;
        System.out.println("5. 100000 numbers: ");
        arrcpy = copyArray(arr5);
        MergeSort.mergeSort(arrcpy, 0, arrcpy.length-1);
        MergeSort.printTime();
        mergeTime[4] = MergeSort.totalTime;
        System.out.println("6. 1000000 numbers: ");
        arrcpy = copyArray(arr6);
        MergeSort.mergeSort(arrcpy, 0, arrcpy.length-1);
        MergeSort.printTime();
        mergeTime[5] = MergeSort.totalTime;
        System.out.println("7. 10000000 numbers: ");
        arrcpy = copyArray(arr7);
        MergeSort.mergeSort(arrcpy, 0, arrcpy.length-1);
        MergeSort.printTime();
        mergeTime[6] = MergeSort.totalTime;
        System.out.println();
    } // end of runMergeSort

    static void runHeapSort(int[] arr1, int[] arr2, int[] arr3, int[] arr4, int[] arr5, int[] arr6, int[] arr7){
        System.out.print("Heap Sort: \n\n");
        int[] arrcpy; // variable used to get unsorted array for each algorithm
        arrcpy = copyArray(arr1);
        System.out.println("1. 10 numbers: ");
        printGeneratedArray(arrcpy);
        Heapsort.heapSort(arrcpy);
        printSortedArray(arrcpy);
        Heapsort.printTime();
        heapTime[0] = Heapsort.totalTime;
        System.out.println("2. 100 numbers: ");
        arrcpy = copyArray(arr2);
        Heapsort.heapSort(arrcpy);
        Heapsort.printTime();
        heapTime[1] = Heapsort.totalTime;
        System.out.println("3. 1000 numbers: ");
        arrcpy = copyArray(arr3);
        Heapsort.heapSort(arrcpy);
        Heapsort.printTime();
        heapTime[2] = Heapsort.totalTime;
        System.out.println("4. 10000 numbers: ");
        arrcpy = copyArray(arr4);
        Heapsort.heapSort(arrcpy);
        Heapsort.printTime();
        heapTime[3] = Heapsort.totalTime;
        System.out.println("5. 100000 numbers: ");
        arrcpy = copyArray(arr5);
        Heapsort.heapSort(arrcpy);
        Heapsort.printTime();
        heapTime[4] = Heapsort.totalTime;
        System.out.println("6. 1000000 numbers: ");
        arrcpy = copyArray(arr6);
        Heapsort.heapSort(arrcpy);
        Heapsort.printTime();
        heapTime[5] = Heapsort.totalTime;
        System.out.println("7. 10000000 numbers: ");
        arrcpy = copyArray(arr7);
        Heapsort.heapSort(arrcpy);
        Heapsort.printTime();
        heapTime[6] = Heapsort.totalTime;
        System.out.println();
    } // end of runHeapSort

    static void runRandomizedQuicksort(int[] arr1, int[] arr2, int[] arr3, int[] arr4, int[] arr5, int[] arr6, int[] arr7){
        System.out.print("Randomized Quick Sort: \n\n");
        int[] arrcpy; // variable used to get unsorted array for each algorithm
        arrcpy = copyArray(arr1);
        System.out.println("1. 10 numbers: ");
        printGeneratedArray(arrcpy);
        RandomizedQuicksort.randomizedQuicksort(arrcpy, 0, arrcpy.length - 1);
        printSortedArray(arrcpy);
        RandomizedQuicksort.printTime();
        quickTime[0] = RandomizedQuicksort.totalTime;
        System.out.println("2. 100 numbers: ");
        arrcpy = copyArray(arr2);
        RandomizedQuicksort.randomizedQuicksort(arrcpy, 0, arrcpy.length - 1);
        RandomizedQuicksort.printTime();
        quickTime[1] = RandomizedQuicksort.totalTime;
        System.out.println("3. 1000 numbers: ");
        arrcpy = copyArray(arr3);
        RandomizedQuicksort.randomizedQuicksort(arrcpy, 0, arrcpy.length - 1);
        RandomizedQuicksort.printTime();
        quickTime[2] = RandomizedQuicksort.totalTime;
        System.out.println("4. 10000 numbers: ");
        arrcpy = copyArray(arr4);
        RandomizedQuicksort.randomizedQuicksort(arrcpy, 0, arrcpy.length - 1);
        RandomizedQuicksort.printTime();
        quickTime[3] = RandomizedQuicksort.totalTime;
        System.out.println("5. 100000 numbers: ");
        arrcpy = copyArray(arr5);
        RandomizedQuicksort.randomizedQuicksort(arrcpy, 0, arrcpy.length - 1);
        RandomizedQuicksort.printTime();
        quickTime[4] = RandomizedQuicksort.totalTime;
        System.out.println("6. 1000000 numbers: ");
        arrcpy = copyArray(arr6);
        RandomizedQuicksort.randomizedQuicksort(arrcpy, 0, arrcpy.length - 1);
        RandomizedQuicksort.printTime();
        quickTime[5] = RandomizedQuicksort.totalTime;
        System.out.println("7. 10000000 numbers: ");
        arrcpy = copyArray(arr7);
        RandomizedQuicksort.randomizedQuicksort(arrcpy, 0, arrcpy.length - 1);
        RandomizedQuicksort.printTime();
        quickTime[6] = RandomizedQuicksort.totalTime;
        System.out.println();
    } // end of runRandomizedQuicksort

    public static void main(String[] args) {

        int[] arr1 = createArray(10); // randomly generates array of 10 numbers
        int[] arr2 = createArray(100); // randomly generates array of 100 numbers
        int[] arr3 = createArray(1000); // randomly generates array of 1000 numbers
        int[] arr4 = createArray(10000); // randomly generates array of 10000 numbers
        int[] arr5 = createArray(100000); // randomly generates array of 100000 numbers
        int[] arr6 = createArray(1000000); // randomly generates array of 1000000 numbers
        int[] arr7 = createArray(10000000); // randomly generates array of 10000000 numbers

        // Insertion Sort algorithm is called for all possible array sizes
        runInsertionSort(arr1, arr2, arr3, arr4, arr5, arr6, arr7);

        // Merge Sort algorithm is called for all possible array sizes
        runMergeSort(arr1, arr2, arr3, arr4, arr5, arr6, arr7);

        // Heap Sort algorithm is called for all possible array sizes
        runHeapSort(arr1, arr2, arr3, arr4, arr5, arr6, arr7);

        // Randomized Quick Sort algorithm is called for all possible array sizes
        runRandomizedQuicksort(arr1, arr2, arr3, arr4, arr5, arr6, arr7);

        printTable(); // print table of all elapsed time so far

    }// end of main

} // end of class