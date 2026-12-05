package io.github.indraftsolutions.sharefile.core.exception;

/** Thrown when OAuth2 token acquisition or refresh fails. */
public class ShareFileAuthenticationException extends ShareFileException {

  /**
   * Creates a ShareFileAuthenticationException with the supplied failure details.
   *
   * @param message description of the failure
   */
  public ShareFileAuthenticationException(String message) {
    super(message);
  }

  /**
   * Creates a ShareFileAuthenticationException with the supplied failure details.
   *
   * @param message description of the failure
   * @param cause underlying cause
   */
  public ShareFileAuthenticationException(String message, Throwable cause) {
    super(message, cause);
  }
}
