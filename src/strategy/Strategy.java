package strategy;

public interface Strategy<T,R> {
    R execute(T param);
}
