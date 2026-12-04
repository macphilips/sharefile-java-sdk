package io.github.indraftsolutions.sharefile.core.exception;

/** Thrown when the ShareFile API returns 403 Forbidden. */
public class ShareFileForbiddenException extends ShareFileApiException {

  /**
   * Creates a ShareFileForbiddenException with the supplied failure details.
   *
   * @param errorCode ShareFile error code
   * @param errorMessage ShareFile error description
   * @param requestId request correlation ID
   * @param requestMethod HTTP request method
   * @param requestUri HTTP request URI
   */
  public ShareFileForbiddenException(
      String errorCode,
      String errorMessage,
      String requestId,
      String requestMethod,
      String requestUri) {
    super(403, errorCode, errorMessage, requestId, requestMethod, requestUri);
  }
}
