package Main;

import java.awt.*;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

import Algorithms.MergeSort.MergeSort;
import Algorithms.QuickSort.Pivot.FirstElementPivot;
import Algorithms.QuickSort.Pivot.RandomElementPivot;
import Algorithms.QuickSort.QuickSort;
import Algorithms.QuickSort.SwapQuickSort;
import SavingResults.ResultWriter;
import core.AbstractSortingAlgorithm;
import core.AbstractSwappingSortingAlgorithm;
import testing.*;
import testing.comparators.IntegerComparator;
import testing.comparators.MarkedValueComparator;
import testing.generation.*;
import testing.generation.conversion.LinkedListGenerator;
import testing.generation.conversion.MarkingGenerator;
import testing.results.swapping.Result;

public class Main {

	public static void main(String[] args) {
		/*Algorytmy przetestuj na wariantach kolekcji z poprzedniej listy. Sprawdź, czy
		implementacje są tak samo efektywne dla list i tablic. Przygotuj wykresy
		metryk jak dla listy 5.
		 */

		Comparator<MarkedValue<Integer>> markedComparator = new MarkedValueComparator<Integer>(new IntegerComparator());

		Generator<Integer> generator = new ShuffledIntegerArrayGenerator();
		Generator<MarkedValue<Integer>> generatorLL = new LinkedListGenerator<>(generator);
		Generator<MarkedValue<Integer>> generatorAL = new MarkingGenerator<>(generator);


		ArrayList<Integer> amountOfElements = new ArrayList<>(Arrays.asList(0, 5, 50, 100, 200, 250, 500, 750, 1000, 1500, 2500, 3000, 4000, 5000, 6000, 7000, 8000, 8500, 9000, 10000));
		startSimulation(amountOfElements, markedComparator, generatorLL, generatorAL, "Wyniki.txt");

		ArrayList<Integer> list = new ArrayList<>(Arrays.asList(120, 1, 55, 88, 55, 451));
//		MergeSort<Integer> mergeSort = new MergeSort<>(new Comparator<Integer>() {
//			@Override
//			public int compare(Integer o1, Integer o2) {
//				return o1-o2;
//			}
//		});
//		System.out.println(mergeSort.sort(list));

//		SwapQuickSort<Integer> quickSort = new SwapQuickSort<>(new Comparator<Integer>() {
//			@Override
//			public int compare(Integer o1, Integer o2) {
//				return o1-o2;
//			}
//		}, new FirstElementPivot());
//		System.out.println(quickSort.sort(list));
	}

	private static <T> void startSimulation(ArrayList<Integer> arrayList, Comparator<MarkedValue<T>> markedComparator, Generator<MarkedValue<T>> generatorLL, Generator<MarkedValue<T>> generatorAL, String nameFile){
		ResultWriter.clearFile(nameFile);
		for(Integer i : arrayList){
			ResultWriter.writeALine(nameFile,i);
			printAllStatistics(markedComparator, generatorLL, generatorAL, i, nameFile);
			ResultWriter.goToNextLine(nameFile);
		}
	}


	private static <T> void printAllStatistics(Comparator<MarkedValue<T>> markedComparator, Generator<MarkedValue<T>> generatorLL, Generator<MarkedValue<T>> generatorAL, int size, String fileName) {
		printStatistics(new MergeSort<>(markedComparator), generatorLL, size, fileName);
		printStatistics(new QuickSort<MarkedValue<T>>(markedComparator, new FirstElementPivot()), generatorLL, size, fileName);
		printStatistics(new QuickSort<MarkedValue<T>>(markedComparator, new RandomElementPivot()), generatorLL, size, fileName);
		printStatistics(new MergeSort<>(markedComparator), generatorAL, size, fileName);
		printStatistics(new QuickSort<MarkedValue<T>>(markedComparator, new FirstElementPivot()), generatorAL, size, fileName);
		printStatistics(new QuickSort<MarkedValue<T>>(markedComparator, new RandomElementPivot()), generatorAL, size, fileName);
	}


	private static <T> void printStatistics(AbstractSwappingSortingAlgorithm<MarkedValue<T>> algorithm, Generator<MarkedValue<T>> generator, int size, String fileName) {
		testing.results.swapping.Result result = (Result) Tester.runNTimes(algorithm, generator, size, 50, fileName);

		printStatisticsResult("time [ms]", result.averageTimeInMilliseconds(), result.timeStandardDeviation());
		printStatisticsResult("comparisons", result.averageComparisons(), result.comparisonsStandardDeviation());
		printStatisticsResult("swaps", result.averageSwaps(), result.swapsStandardDeviation());

		System.out.println("always sorted: " + result.sorted());
		System.out.println("always stable: " + result.stable());
		System.out.println();
	}

	private static <T> void printStatistics(AbstractSortingAlgorithm<MarkedValue<T>> algorithm, Generator<MarkedValue<T>> generator, int size, String fileName) {
		testing.results.Result result = Tester.runNTimes(algorithm, generator, size, 50, fileName);

//		printStatisticsResult("time [ms]", result.averageTimeInMilliseconds(), result.timeStandardDeviation());
//		printStatisticsResult("comparisons", result.averageComparisons(), result.comparisonsStandardDeviation());
//
//		System.out.println("always sorted: " + result.sorted());
//		System.out.println("always stable: " + result.stable());
//		System.out.println();
	}
	private static void printStatisticsResult(String label, double average, double stdDev) {
		System.out.println(label + ": " + double2String(average) + " +- " + double2String(stdDev));
	}

	private static String double2String(double value) {
		return String.format("%.12f", value);
	}
}
