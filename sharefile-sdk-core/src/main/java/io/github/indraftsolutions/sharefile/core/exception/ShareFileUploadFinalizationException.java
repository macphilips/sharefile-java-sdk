package io.github.indraftsolutions.sharefile.core.exception;

/** Thrown when upload finalization (phase 3) fails. */
public class ShareFileUploadFinalizationException extends ShareFileUploadException {

  /**
   * Creates a ShareFileUploadFinalizationException with the supplied failure details.
   *
   * @param message description of the failure
   * @param bytesTransferred number of bytes transferred
   */
  public ShareFileUploadFinalizationException(String message, long bytesTransferred) {
    super(message, false, -1, bytesTransferred);
  }

  /**
   * Creates a ShareFileUploadFinalizationException with the supplied failure details.
   *
   * @param message description of the failure
   * @param cause underlying cause
   * @param bytesTransferred number of bytes transferred
   */
  public ShareFileUploadFinalizationException(
      String message, Throwable cause, long bytesTransferred) {
    super(message, cause, false, -1, bytesTransferred);
  }
}
