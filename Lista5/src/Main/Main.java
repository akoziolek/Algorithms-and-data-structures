package Main;

import java.util.ArrayList;
import java.util.Comparator;

import SortingAlgorithms.BinarySearchInsertSort;
import SortingAlgorithms.BubbleSort;
import SortingAlgorithms.SelectSort;
import SortingAlgorithms.ShakerSort;
import core.AbstractSwappingSortingAlgorithm;
import testing.*;
import testing.comparators.*;
import testing.generation.*;
import testing.generation.conversion.*;

public class Main {

	public static void main(String[] args) {
		int size = 1000;
		Comparator<MarkedValue<Integer>> markedComparator = new MarkedValueComparator<Integer>(new IntegerComparator());
		//Generator<MarkedValue<Integer>> generator = new MarkingGenerator<Integer>(new RandomIntegerArrayGenerator(1000));
		//Generator<MarkedValue<Integer>> generator = new MarkingGenerator<Integer>(new ShuffledIntegerArrayGenerator());
		//Generator<MarkedValue<Integer>> generator = new MarkingGenerator<Integer>(new OrderedIntegerArrayGenerator());
		Generator<MarkedValue<Integer>> generator = new MarkingGenerator<Integer>(new ReversedIntegerArrayGenerator());

		printAllStatistics(markedComparator, generator, size);

 	}


	private static void printStatisticsResult(String label, double average, double stdDev) {
		System.out.println(label + ": " + double2String(average) + " +- " + double2String(stdDev));
	}
	
	private static String double2String(double value) {
		return String.format("%.12f", value);
	}

	private static <T> void printAllStatistics(Comparator<MarkedValue<T>> markedComparator, Generator<MarkedValue<T>> generator, int size) {
//		System.out.println("Bubble sort:");
//		printStatistics(new BubbleSort<>(markedComparator), generator, size);

		System.out.println("Binary search insertion sort:");
		printStatistics(new BinarySearchInsertSort<>(markedComparator), generator, size);

		System.out.println("Selection sort (max, min):");
		printStatistics(new SelectSort<>(markedComparator), generator, size);

		System.out.println("Shaker sort:");
		printStatistics(new ShakerSort<>(markedComparator), generator, size);


		System.out.println();
	}

	private static <T> void printStatistics(AbstractSwappingSortingAlgorithm<MarkedValue<T>> algorithm, Generator<MarkedValue<T>> generator, int size) {
		testing.results.swapping.Result result = Tester.runNTimes(algorithm, generator, size, 50);

		printStatisticsResult("time [ms]", result.averageTimeInMilliseconds(), result.timeStandardDeviation());
		printStatisticsResult("comparisons", result.averageComparisons(), result.comparisonsStandardDeviation());
		printStatisticsResult("swaps", result.averageSwaps(), result.swapsStandardDeviation());

		System.out.println("always sorted: " + result.sorted());
		System.out.println("always stable: " + result.stable());
		System.out.println();
	}

}
