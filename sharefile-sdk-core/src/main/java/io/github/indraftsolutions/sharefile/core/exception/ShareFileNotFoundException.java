package io.github.indraftsolutions.sharefile.core.exception;

/** Thrown when the ShareFile API returns 404 Not Found. */
public class ShareFileNotFoundException extends ShareFileApiException {

  /**
   * Creates a ShareFileNotFoundException with the supplied failure details.
   *
   * @param errorCode ShareFile error code
   * @param errorMessage ShareFile error description
   * @param requestId request correlation ID
   * @param requestMethod HTTP request method
   * @param requestUri HTTP request URI
   */
  public ShareFileNotFoundException(
      String errorCode,
      String errorMessage,
      String requestId,
      String requestMethod,
      String requestUri) {
    super(404, errorCode, errorMessage, requestId, requestMethod, requestUri);
  }
}
