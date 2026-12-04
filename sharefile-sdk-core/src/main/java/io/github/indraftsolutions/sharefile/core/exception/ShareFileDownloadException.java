package io.github.indraftsolutions.sharefile.core.exception;

/** Thrown when a file download fails. */
public class ShareFileDownloadException extends ShareFileTransferException {

  /**
   * Creates a ShareFileDownloadException with the supplied failure details.
   *
   * @param message description of the failure
   */
  public ShareFileDownloadException(String message) {
    super(message);
  }

  /**
   * Creates a ShareFileDownloadException with the supplied failure details.
   *
   * @param message description of the failure
   * @param cause underlying cause
   */
  public ShareFileDownloadException(String message, Throwable cause) {
    super(message, cause);
  }
}
