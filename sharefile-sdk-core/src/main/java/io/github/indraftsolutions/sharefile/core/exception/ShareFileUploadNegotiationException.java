package io.github.indraftsolutions.sharefile.core.exception;

/** Thrown when upload negotiation (phase 1) fails. */
public class ShareFileUploadNegotiationException extends ShareFileUploadException {

  /**
   * Creates a ShareFileUploadNegotiationException with the supplied failure details.
   *
   * @param message description of the failure
   */
  public ShareFileUploadNegotiationException(String message) {
    super(message, false, -1, 0);
  }

  /**
   * Creates a ShareFileUploadNegotiationException with the supplied failure details.
   *
   * @param message description of the failure
   * @param cause underlying cause
   */
  public ShareFileUploadNegotiationException(String message, Throwable cause) {
    super(message, cause, false, -1, 0);
  }
}
