package io.github.indraftsolutions.sharefile.core.exception;

/** Thrown on connection timeout, DNS resolution failure, or TLS errors. */
public class ShareFileNetworkException extends ShareFileException {

  /**
   * Creates a ShareFileNetworkException with the supplied failure details.
   *
   * @param message description of the failure
   */
  public ShareFileNetworkException(String message) {
    super(message);
  }

  /**
   * Creates a ShareFileNetworkException with the supplied failure details.
   *
   * @param message description of the failure
   * @param cause underlying cause
   */
  public ShareFileNetworkException(String message, Throwable cause) {
    super(message, cause);
  }
}
