package io.github.indraftsolutions.sharefile.client;

import java.time.Duration;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalDouble;

/** Snapshot of transfer progress for an upload or download operation. */
public final class TransferProgress {

  private final long bytesTransferred;
  private final long totalBytes;
  private final Duration elapsed;
  private final TransferState state;
  private final int chunksCompleted;
  private final int totalChunks;

  /**
   * Creates a TransferProgress with the supplied configuration.
   *
   * @param bytesTransferred number of bytes transferred
   * @param totalBytes total transfer size in bytes
   * @param elapsed elapsed transfer time
   * @param state current transfer state
   * @param chunksCompleted number of completed chunks
   * @param totalChunks total number of chunks
   */
  public TransferProgress(
      long bytesTransferred,
      long totalBytes,
      Duration elapsed,
      TransferState state,
      int chunksCompleted,
      int totalChunks) {
    this.bytesTransferred = Math.max(0L, bytesTransferred);
    this.totalBytes = Math.max(0L, totalBytes);
    this.elapsed = Objects.requireNonNull(elapsed, "elapsed must not be null");
    this.state = Objects.requireNonNull(state, "state must not be null");
    this.chunksCompleted = Math.max(0, chunksCompleted);
    this.totalChunks = Math.max(0, totalChunks);
  }

  /**
   * Returns the bytes transferred.
   *
   * @return the bytes transferred
   */
  public long getBytesTransferred() {
    return bytesTransferred;
  }

  /**
   * Returns the total bytes.
   *
   * @return the total bytes
   */
  public long getTotalBytes() {
    return totalBytes;
  }

  /**
   * Returns the percent complete.
   *
   * @return completion percentage from 0 to 100, or zero when the total is unknown
   */
  public double getPercentComplete() {
    if (totalBytes <= 0L) {
      return 0.0d;
    }
    return Math.min(100.0d, (bytesTransferred * 100.0d) / totalBytes);
  }

  /**
   * Returns the elapsed.
   *
   * @return the elapsed
   */
  public Duration getElapsed() {
    return elapsed;
  }

  /**
   * Returns the bytes per second.
   *
   * @return the average transfer rate, or an empty optional when unavailable
   */
  public OptionalDouble getBytesPerSecond() {
    if (elapsed.isZero() || elapsed.isNegative()) {
      return OptionalDouble.empty();
    }
    double seconds = elapsed.toNanos() / 1_000_000_000.0d;
    if (seconds <= 0.0d) {
      return OptionalDouble.empty();
    }
    return OptionalDouble.of(bytesTransferred / seconds);
  }

  /**
   * Returns the estimated time remaining.
   *
   * @return the remaining duration estimate, or an empty optional when unavailable
   */
  public Optional<Duration> getEstimatedTimeRemaining() {
    if (bytesTransferred <= 0L || totalBytes <= bytesTransferred) {
      return Optional.empty();
    }
    OptionalDouble rate = getBytesPerSecond();
    if (rate.isEmpty() || rate.getAsDouble() <= 0.0d) {
      return Optional.empty();
    }
    long remainingBytes = totalBytes - bytesTransferred;
    long nanos = (long) ((remainingBytes / rate.getAsDouble()) * 1_000_000_000L);
    return Optional.of(Duration.ofNanos(Math.max(0L, nanos)));
  }

  /**
   * Returns the state.
   *
   * @return the state
   */
  public TransferState getState() {
    return state;
  }

  /**
   * Returns the chunks completed.
   *
   * @return the chunks completed
   */
  public int getChunksCompleted() {
    return chunksCompleted;
  }

  /**
   * Returns the total chunks.
   *
   * @return the total chunks
   */
  public int getTotalChunks() {
    return totalChunks;
  }
}
