package io.github.indraftsolutions.sharefile.core.exception;

/** Thrown when the ShareFile API returns 400 Bad Request. */
public class ShareFileBadRequestException extends ShareFileApiException {

  /**
   * Creates a ShareFileBadRequestException with the supplied failure details.
   *
   * @param errorCode ShareFile error code
   * @param errorMessage ShareFile error description
   * @param requestId request correlation ID
   * @param requestMethod HTTP request method
   * @param requestUri HTTP request URI
   */
  public ShareFileBadRequestException(
      String errorCode,
      String errorMessage,
      String requestId,
      String requestMethod,
      String requestUri) {
    super(400, errorCode, errorMessage, requestId, requestMethod, requestUri);
  }
}
