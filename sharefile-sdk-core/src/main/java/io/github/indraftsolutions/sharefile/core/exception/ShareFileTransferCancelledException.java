package io.github.indraftsolutions.sharefile.core.exception;

/** Thrown when a transfer is cancelled cooperatively. */
public class ShareFileTransferCancelledException extends ShareFileTransferException {

  /**
   * Creates a ShareFileTransferCancelledException with the supplied failure details.
   *
   * @param message description of the failure
   */
  public ShareFileTransferCancelledException(String message) {
    super(message);
  }
}
