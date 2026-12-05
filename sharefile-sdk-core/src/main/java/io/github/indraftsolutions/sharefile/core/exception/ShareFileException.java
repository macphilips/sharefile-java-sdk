package io.github.indraftsolutions.sharefile.core.exception;

/** Base exception for all ShareFile SDK errors. */
public class ShareFileException extends RuntimeException {

  /**
   * Creates a ShareFileException with the supplied failure details.
   *
   * @param message description of the failure
   */
  public ShareFileException(String message) {
    super(message);
  }

  /**
   * Creates a ShareFileException with the supplied failure details.
   *
   * @param message description of the failure
   * @param cause underlying cause
   */
  public ShareFileException(String message, Throwable cause) {
    super(message, cause);
  }
}
