package io.github.indraftsolutions.sharefile.core.exception;

/** Thrown when writing downloaded bytes to disk fails. */
public class ShareFileDownloadWriteException extends ShareFileDownloadException {

  /**
   * Creates a ShareFileDownloadWriteException with the supplied failure details.
   *
   * @param message description of the failure
   * @param cause underlying cause
   */
  public ShareFileDownloadWriteException(String message, Throwable cause) {
    super(message, cause);
  }
}
