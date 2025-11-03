package testing;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

import core.AbstractSortingAlgorithm;
import core.AbstractSwappingSortingAlgorithm;

import measuring.Statistics;
import measuring.Timer;

import testing.generation.Generator;
import testing.results.*;

public class Tester {

	public static <T> testing.results.swapping.RunResult runOnce(AbstractSwappingSortingAlgorithm<MarkedValue<T>> algorithm,
																 Generator<MarkedValue<T>> generator, int size) {
		return repack(runOnce((AbstractSortingAlgorithm<MarkedValue<T>>) algorithm, generator, size),
					  algorithm.swaps());
	}

	public static <T> RunResult runOnce(AbstractSortingAlgorithm<MarkedValue<T>> algorithm,
										Generator<MarkedValue<T>> generator, int size) {
		algorithm.reset();
		
		List<MarkedValue<T>> list = generator.generate(size);
		Timer timer = new Timer();

		timer.start();
		algorithm.sort(list);
		timer.stop();
		
		return new RunResult(timer.durationMillis(), algorithm.comparisons(),
							 ListChecker.isSorted(list, algorithm.baseComparator()),
							 ListChecker.isStable(list, algorithm.baseComparator()));
	}

	public static <T> testing.results.swapping.Result runNTimes(AbstractSwappingSortingAlgorithm<MarkedValue<T>> algorithm,
									   							Generator<MarkedValue<T>> generator,
																int size, int repetitions, String fileName) {
		Statistics time = new Statistics();
		Statistics comparisons = new Statistics();
		Statistics swaps = new Statistics();

		boolean sorted = true;
		boolean stable = true;

		for(int n = 0; n < repetitions; ++n) {
			testing.results.swapping.RunResult result = runOnce(algorithm, generator, size);

			time.update(result.timeInMilliseconds());
			comparisons.update(result.comparisons());
			swaps.update(result.swaps());

			sorted = sorted && result.sorted();
			stable = stable && result.stable();
		}
		testing.results.swapping.Result result = new testing.results.swapping.Result(time.average(), time.standardDeviation(),
				comparisons.average(), comparisons.standardDeviation(),
				swaps.average(), swaps.standardDeviation(), sorted, stable);
		//result.saveResult(fileName);
		writeStringToFile(result.toString(), fileName);
		return result;
	}

	public static <T> Result runNTimes(AbstractSortingAlgorithm<MarkedValue<T>> algorithm,
									   Generator<MarkedValue<T>> generator, int size, int repetitions, String fileName) {
		Statistics time = new Statistics();
		Statistics comparisons = new Statistics();
		
		boolean sorted = true;
		boolean stable = true;
		
		for(int n = 0; n < repetitions; ++n) {
			RunResult result = runOnce(algorithm, generator, size);

			time.update(result.timeInMilliseconds());
			comparisons.update(result.comparisons());
			
			sorted = sorted && result.sorted();
			stable = stable && result.stable();
		}

		Result result =  new Result(time.average(), time.standardDeviation(),
				comparisons.average(), comparisons.standardDeviation(),
				sorted, stable);
		//result.saveResult(fileName);
		writeStringToFile(result.toString(), fileName);
		return result;
	}

	private static testing.results.swapping.RunResult repack(RunResult result, long swaps) {
		return new testing.results.swapping.RunResult(result.timeInMilliseconds(), result.comparisons(), swaps,
													  result.sorted(), result.stable());
	}


	private static void writeStringToFile(String sentence, String fileName){
		try (BufferedWriter br = new BufferedWriter(new FileWriter(fileName, true))) {
			br.write(sentence);
			//br.newLine();
			System.out.println("zapisano");
		}
		catch (IOException e) {
			System.out.println("Niepoprawna nazwa pliku");
		}
	}
}
