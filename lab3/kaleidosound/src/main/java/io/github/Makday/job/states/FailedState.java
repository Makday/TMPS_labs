package io.github.Makday.job.states;

public class FailedState implements JobState {
  @Override public JobState retry() { return new QueuedState(); }
}
