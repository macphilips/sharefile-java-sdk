package io.github.indraftsolutions.sharefile.core.exception;

/** Base exception for upload and download errors. */
public class ShareFileTransferException extends ShareFileException {

  /**
   * Creates a ShareFileTransferException with the supplied failure details.
   *
   * @param message description of the failure
   */
  public ShareFileTransferException(String message) {
    super(message);
  }

  /**
   * Creates a ShareFileTransferException with the supplied failure details.
   *
   * @param message description of the failure
   * @param cause underlying cause
   */
  public ShareFileTransferException(String message, Throwable cause) {
    super(message, cause);
  }
}
