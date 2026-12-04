package io.github.indraftsolutions.sharefile.core.exception;

/** Thrown when an async operation polling exceeds the specified timeout. */
public class ShareFileTimeoutException extends ShareFileException {

  /**
   * Creates a ShareFileTimeoutException with the supplied failure details.
   *
   * @param message description of the failure
   */
  public ShareFileTimeoutException(String message) {
    super(message);
  }

  /**
   * Creates a ShareFileTimeoutException with the supplied failure details.
   *
   * @param message description of the failure
   * @param cause underlying cause
   */
  public ShareFileTimeoutException(String message, Throwable cause) {
    super(message, cause);
  }
}
