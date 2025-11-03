package testing.generation;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class ShuffledIntegerArrayGenerator implements Generator<Integer> {

	private long seed;
	private Random rng;
	private OrderedIntegerArrayGenerator integerSequenceGenetator;
	
	public ShuffledIntegerArrayGenerator() {
		rng = new Random();
		this.seed = rng.nextLong();
		rng = new Random(seed);
		integerSequenceGenetator = new OrderedIntegerArrayGenerator();
	}
	
	public ShuffledIntegerArrayGenerator(long seed) {
		this.seed = seed;
		rng = new Random(seed);
		integerSequenceGenetator = new OrderedIntegerArrayGenerator();
	}

	@Override
	public ArrayList<Integer> generate(int size) {
		ArrayList<Integer> list = integerSequenceGenetator.generate(size);
		
		Collections.shuffle(list, rng);
		
		return list;
	}

	@Override
	public Generator<Integer> copy() {
		return new ShuffledIntegerArrayGenerator(this.seed);
	}
}