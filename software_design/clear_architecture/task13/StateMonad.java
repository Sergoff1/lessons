package clear_architecture.task13;

import java.util.function.Function;

public class StateMonad<S, A> {

    private final Function<S, Result<A, S>> function;

    public StateMonad(Function<S, Result<A, S>> function) {
        this.function = function;
    }

    public <B> StateMonad<S, B> bind(Function<A, StateMonad<S, B>> f) {
        return new StateMonad<>(state -> {
            Result<A, S> result = function.apply(state);
            StateMonad<S, B> nextState = f.apply(result.value);
            return nextState.run(result.state);
        });
    }

    public Result<A, S> run(S initialState) {
        return function.apply(initialState);
    }

    public record Result<A, S>(A value, S state) {}
}
