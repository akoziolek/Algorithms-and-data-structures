package testing.generation;

import java.util.List;

public interface Generator<T> {
	List<T> generate(int size);

	Generator<T> copy();
}
