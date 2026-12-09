package Strategy;

public interface Strategy<T,R> {
    R execute(T param);
}
