package io.github.indraftsolutions.sharefile.client;

/** Canonical metric names emitted by the ShareFile SDK client module. */
public final class MetricNames {

  /** Metric name for http requests. */
  public static final String HTTP_REQUESTS = "sharefile.http.requests";

  /** Metric name for http requests active. */
  public static final String HTTP_REQUESTS_ACTIVE = "sharefile.http.requests.active";

  /** Metric name for http errors. */
  public static final String HTTP_ERRORS = "sharefile.http.errors";

  /** Metric name for auth token refresh. */
  public static final String AUTH_TOKEN_REFRESH = "sharefile.auth.token.refresh";

  /** Metric name for auth token expiry. */
  public static final String AUTH_TOKEN_EXPIRY = "sharefile.auth.token.expiry";

  /** Metric name for retry attempts. */
  public static final String RETRY_ATTEMPTS = "sharefile.retry.attempts";

  /** Metric name for transfer active. */
  public static final String TRANSFER_ACTIVE = "sharefile.transfer.active";

  /** Metric name for transfer upload bytes. */
  public static final String TRANSFER_UPLOAD_BYTES = "sharefile.transfer.upload.bytes";

  /** Metric name for transfer upload duration. */
  public static final String TRANSFER_UPLOAD_DURATION = "sharefile.transfer.upload.duration";

  /** Metric name for transfer download bytes. */
  public static final String TRANSFER_DOWNLOAD_BYTES = "sharefile.transfer.download.bytes";

  /** Metric name for transfer download duration. */
  public static final String TRANSFER_DOWNLOAD_DURATION = "sharefile.transfer.download.duration";

  private MetricNames() {}
}
