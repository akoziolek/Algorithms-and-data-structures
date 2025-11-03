public interface IExecutor<T, R> {
    void execute(T value);
    R getResult();
}
