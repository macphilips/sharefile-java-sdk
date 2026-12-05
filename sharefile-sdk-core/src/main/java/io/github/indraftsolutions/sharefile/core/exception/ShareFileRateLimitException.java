package io.github.indraftsolutions.sharefile.core.exception;

import lombok.Getter;

/** Thrown when the ShareFile API returns 429 Too Many Requests. */
@Getter
public class ShareFileRateLimitException extends ShareFileApiException {

  /** The server-requested retry delay in seconds. */
  private final long retryAfterSeconds;

  /**
   * Creates a ShareFileRateLimitException with the supplied failure details.
   *
   * @param errorCode ShareFile error code
   * @param errorMessage ShareFile error description
   * @param requestId request correlation ID
   * @param requestMethod HTTP request method
   * @param requestUri HTTP request URI
   * @param retryAfterSeconds server-requested retry delay in seconds
   */
  public ShareFileRateLimitException(
      String errorCode,
      String errorMessage,
      String requestId,
      String requestMethod,
      String requestUri,
      long retryAfterSeconds) {
    super(429, errorCode, errorMessage, requestId, requestMethod, requestUri);
    this.retryAfterSeconds = retryAfterSeconds;
  }
}
