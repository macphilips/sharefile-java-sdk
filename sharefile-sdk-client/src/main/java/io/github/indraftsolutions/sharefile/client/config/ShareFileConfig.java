package io.github.indraftsolutions.sharefile.client.config;

import java.time.Duration;
import java.util.Objects;
import java.util.regex.Pattern;

/**
 * Configuration for the ShareFile SDK client.
 *
 * <p>Holds connection settings, timeouts, and the computed base API URL. Create instances via the
 * {@link Builder}:
 *
 * <pre>{@code
 * ShareFileConfig config = ShareFileConfig.builder()
 *     .subdomain("mycompany")
 *     .connectTimeout(Duration.ofSeconds(15))
 *     .build();
 * }</pre>
 */
public final class ShareFileConfig {

  private static final String DEFAULT_API_CONTROL_PLANE = "sharefile.com";
  private static final Pattern DNS_LABEL =
      Pattern.compile("[A-Za-z0-9](?:[A-Za-z0-9-]{0,61}[A-Za-z0-9])?");
  private static final int MAX_HOSTNAME_LENGTH = 253;
  private static final Duration DEFAULT_CONNECT_TIMEOUT = Duration.ofSeconds(10);
  private static final Duration DEFAULT_READ_TIMEOUT = Duration.ofSeconds(30);
  private static final Duration DEFAULT_UPLOAD_TIMEOUT = Duration.ofSeconds(300);
  private static final Duration DEFAULT_DOWNLOAD_TIMEOUT = Duration.ofSeconds(300);
  private static final Duration DEFAULT_TOKEN_REFRESH_BUFFER = Duration.ofMinutes(5);

  private final String subdomain;
  private final String apiControlPlane;
  private final Duration connectTimeout;
  private final Duration readTimeout;
  private final Duration uploadTimeout;
  private final Duration downloadTimeout;
  private final Duration tokenRefreshBuffer;
  private final String baseUrl;

  private ShareFileConfig(Builder builder) {
    this.subdomain = requireSubdomain(builder.subdomain);
    this.apiControlPlane = requireHostname(builder.apiControlPlane, "apiControlPlane");
    this.connectTimeout = builder.connectTimeout;
    this.readTimeout = builder.readTimeout;
    this.uploadTimeout = builder.uploadTimeout;
    this.downloadTimeout = builder.downloadTimeout;
    this.tokenRefreshBuffer = builder.tokenRefreshBuffer;
    this.baseUrl = "https://%s.sf-api.com/sf/v3".formatted(subdomain);
  }

  /**
   * Creates a new builder.
   *
   * @return a new builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Returns the subdomain.
   *
   * @return the subdomain
   */
  public String getSubdomain() {
    return subdomain;
  }

  /**
   * Returns the API control plane.
   *
   * @return the API control plane
   */
  public String getApiControlPlane() {
    return apiControlPlane;
  }

  /**
   * Returns the connect timeout.
   *
   * @return the connect timeout
   */
  public Duration getConnectTimeout() {
    return connectTimeout;
  }

  /**
   * Returns the read timeout.
   *
   * @return the read timeout
   */
  public Duration getReadTimeout() {
    return readTimeout;
  }

  /**
   * Returns the upload timeout.
   *
   * @return the upload timeout
   */
  public Duration getUploadTimeout() {
    return uploadTimeout;
  }

  /**
   * Returns the download timeout.
   *
   * @return the download timeout
   */
  public Duration getDownloadTimeout() {
    return downloadTimeout;
  }

  /**
   * Returns the token refresh buffer.
   *
   * @return the token refresh buffer
   */
  public Duration getTokenRefreshBuffer() {
    return tokenRefreshBuffer;
  }

  /**
   * Returns the computed base API URL, e.g. {@code https://mycompany.sf-api.com/sf/v3}.
   *
   * @return the API base URL
   */
  public String getBaseUrl() {
    return baseUrl;
  }

  /**
   * Returns the token endpoint URL, e.g. {@code https://mycompany.sharefile.com/oauth/token}.
   *
   * @return the OAuth token endpoint URL
   */
  public String getTokenEndpointUrl() {
    return "https://%s.%s/oauth/token".formatted(subdomain, apiControlPlane);
  }

  /** Mutable builder for {@link ShareFileConfig}. */
  public static final class Builder {

    private String subdomain;
    private String apiControlPlane = DEFAULT_API_CONTROL_PLANE;
    private Duration connectTimeout = DEFAULT_CONNECT_TIMEOUT;
    private Duration readTimeout = DEFAULT_READ_TIMEOUT;
    private Duration uploadTimeout = DEFAULT_UPLOAD_TIMEOUT;
    private Duration downloadTimeout = DEFAULT_DOWNLOAD_TIMEOUT;
    private Duration tokenRefreshBuffer = DEFAULT_TOKEN_REFRESH_BUFFER;

    private Builder() {}

    /**
     * Sets the ShareFile account subdomain (required).
     *
     * @param subdomain the tenant subdomain, e.g. {@code "mycompany"}
     * @return this builder
     */
    public Builder subdomain(String subdomain) {
      this.subdomain = requireSubdomain(subdomain);
      return this;
    }

    /**
     * Sets the API control plane hostname. Defaults to {@code "sharefile.com"}.
     *
     * @param apiControlPlane the control plane hostname
     * @return this builder
     */
    public Builder apiControlPlane(String apiControlPlane) {
      this.apiControlPlane = requireHostname(apiControlPlane, "apiControlPlane");
      return this;
    }

    /**
     * Sets the connect timeout. Defaults to 10 seconds.
     *
     * @param connectTimeout the connect timeout duration
     * @return this builder
     */
    public Builder connectTimeout(Duration connectTimeout) {
      this.connectTimeout =
          Objects.requireNonNull(connectTimeout, "connectTimeout must not be null");
      return this;
    }

    /**
     * Sets the read timeout for JSON API calls. Defaults to 30 seconds.
     *
     * @param readTimeout the read timeout duration
     * @return this builder
     */
    public Builder readTimeout(Duration readTimeout) {
      this.readTimeout = Objects.requireNonNull(readTimeout, "readTimeout must not be null");
      return this;
    }

    /**
     * Sets the upload timeout. Defaults to 300 seconds.
     *
     * @param uploadTimeout the upload timeout duration
     * @return this builder
     */
    public Builder uploadTimeout(Duration uploadTimeout) {
      this.uploadTimeout = Objects.requireNonNull(uploadTimeout, "uploadTimeout must not be null");
      return this;
    }

    /**
     * Sets the download timeout. Defaults to 300 seconds.
     *
     * @param downloadTimeout the download timeout duration
     * @return this builder
     */
    public Builder downloadTimeout(Duration downloadTimeout) {
      this.downloadTimeout =
          Objects.requireNonNull(downloadTimeout, "downloadTimeout must not be null");
      return this;
    }

    /**
     * Sets the buffer duration for proactive token refresh. Defaults to 5 minutes.
     *
     * <p>The token will be refreshed proactively when 80% of the {@code expires_in} duration has
     * elapsed.
     *
     * @param tokenRefreshBuffer the token refresh buffer duration
     * @return this builder
     */
    public Builder tokenRefreshBuffer(Duration tokenRefreshBuffer) {
      this.tokenRefreshBuffer =
          Objects.requireNonNull(tokenRefreshBuffer, "tokenRefreshBuffer must not be null");
      return this;
    }

    /**
     * Builds an immutable {@link ShareFileConfig}.
     *
     * @throws NullPointerException if subdomain has not been set
     * @return the configured instance
     */
    public ShareFileConfig build() {
      return new ShareFileConfig(this);
    }
  }

  private static String requireSubdomain(String subdomain) {
    String value = Objects.requireNonNull(subdomain, "subdomain must not be null");
    if (!DNS_LABEL.matcher(value).matches()) {
      throw new IllegalArgumentException(
          "subdomain must be a single DNS label without a scheme, path, or reserved characters");
    }
    return value;
  }

  private static String requireHostname(String hostname, String name) {
    String value = Objects.requireNonNull(hostname, name + " must not be null");
    if (value.length() > MAX_HOSTNAME_LENGTH || value.endsWith(".")) {
      throw new IllegalArgumentException(name + " must be a hostname");
    }
    String[] labels = value.split("\\.", -1);
    if (labels.length == 0) {
      throw new IllegalArgumentException(name + " must be a hostname");
    }
    for (String label : labels) {
      if (!DNS_LABEL.matcher(label).matches()) {
        throw new IllegalArgumentException(
            name + " must be a hostname without a scheme, path, or reserved characters");
      }
    }
    return value;
  }
}
