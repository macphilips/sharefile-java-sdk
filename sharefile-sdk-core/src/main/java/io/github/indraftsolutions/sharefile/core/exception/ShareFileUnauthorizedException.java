package io.github.indraftsolutions.sharefile.core.exception;

/** Thrown when the ShareFile API returns 401 Unauthorized. */
public class ShareFileUnauthorizedException extends ShareFileApiException {

  /**
   * Creates a ShareFileUnauthorizedException with the supplied failure details.
   *
   * @param errorCode ShareFile error code
   * @param errorMessage ShareFile error description
   * @param requestId request correlation ID
   * @param requestMethod HTTP request method
   * @param requestUri HTTP request URI
   */
  public ShareFileUnauthorizedException(
      String errorCode,
      String errorMessage,
      String requestId,
      String requestMethod,
      String requestUri) {
    super(401, errorCode, errorMessage, requestId, requestMethod, requestUri);
  }
}
