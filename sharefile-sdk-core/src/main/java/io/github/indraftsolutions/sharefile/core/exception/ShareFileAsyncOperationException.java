package io.github.indraftsolutions.sharefile.core.exception;

import io.github.indraftsolutions.sharefile.core.model.AsyncOperation;
import lombok.Getter;

/** Thrown when an API call returns an {@code AsyncOperation} instead of the expected entity. */
@Getter
public class ShareFileAsyncOperationException extends ShareFileException {

  /** The asynchronous operation that failed. */
  private final AsyncOperation asyncOperation;

  /**
   * Creates a ShareFileAsyncOperationException with the supplied failure details.
   *
   * @param message description of the failure
   * @param asyncOperation asynchronous operation that failed
   */
  public ShareFileAsyncOperationException(String message, AsyncOperation asyncOperation) {
    super(message);
    this.asyncOperation = asyncOperation;
  }
}
