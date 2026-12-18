package clear_architecture.task17;


import clear_architecture.task17.result.Result;

import java.util.function.BiFunction;

public class StateMonad<S, A> {

    private final S state;
    private final A log;

    public StateMonad(S state, A log) {
        this.state = state;
        this.log = log;
    }

    public StateMonad<S, A> bind(BiFunction<S, A, Result<S, A>> f) {
        Result<S, A> result = f.apply(state, log);
        return new StateMonad<>(result.state(), result.log());
    }

    public Result<S, A> unwrap() {
        return new Result<>(state, log);
    }

}
