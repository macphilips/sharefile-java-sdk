package io.github.indraftsolutions.sharefile.core.exception;

/** Thrown when the ShareFile API returns a 5xx server error. */
public class ShareFileServerException extends ShareFileApiException {

  /**
   * Creates a ShareFileServerException with the supplied failure details.
   *
   * @param httpStatus HTTP response status code
   * @param errorCode ShareFile error code
   * @param errorMessage ShareFile error description
   * @param requestId request correlation ID
   * @param requestMethod HTTP request method
   * @param requestUri HTTP request URI
   */
  public ShareFileServerException(
      int httpStatus,
      String errorCode,
      String errorMessage,
      String requestId,
      String requestMethod,
      String requestUri) {
    super(httpStatus, errorCode, errorMessage, requestId, requestMethod, requestUri);
  }

  /**
   * Creates a ShareFileServerException with the supplied failure details.
   *
   * @param httpStatus HTTP response status code
   * @param errorCode ShareFile error code
   * @param errorMessage ShareFile error description
   * @param requestId request correlation ID
   * @param requestMethod HTTP request method
   * @param requestUri HTTP request URI
   * @param cause underlying cause
   */
  public ShareFileServerException(
      int httpStatus,
      String errorCode,
      String errorMessage,
      String requestId,
      String requestMethod,
      String requestUri,
      Throwable cause) {
    super(httpStatus, errorCode, errorMessage, requestId, requestMethod, requestUri, cause);
  }
}
