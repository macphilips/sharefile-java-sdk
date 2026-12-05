package io.github.indraftsolutions.sharefile.core.exception;

import lombok.Getter;

/** Exception thrown when the ShareFile API returns an error response. */
@Getter
public class ShareFileApiException extends ShareFileException {

  /** The HTTP response status code. */
  private final int httpStatus;

  /** The ShareFile error code. */
  private final String errorCode;

  /** The ShareFile error description. */
  private final String errorMessage;

  /** The request correlation ID. */
  private final String requestId;

  /** The HTTP request method. */
  private final String requestMethod;

  /** The HTTP request URI. */
  private final String requestUri;

  /**
   * Creates a ShareFileApiException with the supplied failure details.
   *
   * @param httpStatus HTTP response status code
   * @param errorCode ShareFile error code
   * @param errorMessage ShareFile error description
   * @param requestId request correlation ID
   * @param requestMethod HTTP request method
   * @param requestUri HTTP request URI
   */
  public ShareFileApiException(
      int httpStatus,
      String errorCode,
      String errorMessage,
      String requestId,
      String requestMethod,
      String requestUri) {
    super(
        "ShareFile API error %d: %s (requestId=%s, %s %s)"
            .formatted(httpStatus, errorMessage, requestId, requestMethod, requestUri));
    this.httpStatus = httpStatus;
    this.errorCode = errorCode;
    this.errorMessage = errorMessage;
    this.requestId = requestId;
    this.requestMethod = requestMethod;
    this.requestUri = requestUri;
  }

  /**
   * Creates a ShareFileApiException with the supplied failure details.
   *
   * @param httpStatus HTTP response status code
   * @param errorCode ShareFile error code
   * @param errorMessage ShareFile error description
   * @param requestId request correlation ID
   * @param requestMethod HTTP request method
   * @param requestUri HTTP request URI
   * @param cause underlying cause
   */
  public ShareFileApiException(
      int httpStatus,
      String errorCode,
      String errorMessage,
      String requestId,
      String requestMethod,
      String requestUri,
      Throwable cause) {
    super(
        "ShareFile API error %d: %s (requestId=%s, %s %s)"
            .formatted(httpStatus, errorMessage, requestId, requestMethod, requestUri),
        cause);
    this.httpStatus = httpStatus;
    this.errorCode = errorCode;
    this.errorMessage = errorMessage;
    this.requestId = requestId;
    this.requestMethod = requestMethod;
    this.requestUri = requestUri;
  }
}
