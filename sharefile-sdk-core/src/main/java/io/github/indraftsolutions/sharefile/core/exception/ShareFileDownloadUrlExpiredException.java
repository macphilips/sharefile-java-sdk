package io.github.indraftsolutions.sharefile.core.exception;

/** Thrown when a resolved download URL has expired. */
public class ShareFileDownloadUrlExpiredException extends ShareFileDownloadException {

  /**
   * Creates a ShareFileDownloadUrlExpiredException with the supplied failure details.
   *
   * @param message description of the failure
   */
  public ShareFileDownloadUrlExpiredException(String message) {
    super(message);
  }
}
