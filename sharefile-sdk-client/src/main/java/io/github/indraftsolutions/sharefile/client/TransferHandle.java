package io.github.indraftsolutions.sharefile.client;

import io.github.indraftsolutions.sharefile.core.exception.ShareFileTimeoutException;
import java.time.Duration;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/**
 * Async handle returned for long-running transfers.
 *
 * @param <T> result type
 */
public interface TransferHandle<T> {

  /**
   * Returns the future completed when the transfer finishes.
   *
   * @return the completion future
   */
  CompletableFuture<T> future();

  /**
   * Returns the latest transfer progress.
   *
   * @return the latest progress snapshot
   */
  TransferProgress progress();

  /**
   * Requests cancellation of the transfer.
   *
   * @return {@code true} when cancellation succeeds
   */
  boolean cancel();

  /**
   * Waits for transfer completion or throws on timeout or failure.
   *
   * <p>Preserves interrupt status when interrupted. Propagates runtime failures from the transfer.
   *
   * @param timeout maximum time to wait
   * @return the transfer result
   * @throws ShareFileTimeoutException if interrupted or the wait times out
   */
  default T awaitOrThrow(Duration timeout) {
    try {
      return future().get(timeout.toMillis(), TimeUnit.MILLISECONDS);
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      throw new ShareFileTimeoutException("Interrupted while waiting for transfer completion", e);
    } catch (TimeoutException e) {
      throw new ShareFileTimeoutException("Timed out waiting for transfer completion", e);
    } catch (ExecutionException e) {
      Throwable cause = e.getCause();
      if (cause instanceof RuntimeException runtimeException) {
        throw runtimeException;
      }
      throw new RuntimeException(cause);
    }
  }
}
