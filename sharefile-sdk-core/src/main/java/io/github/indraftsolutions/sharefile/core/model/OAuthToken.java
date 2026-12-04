package io.github.indraftsolutions.sharefile.core.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.Duration;
import java.time.Instant;

/** Represents an OAuth token response returned by ShareFile authentication endpoints. */
@JsonIgnoreProperties(ignoreUnknown = true)
public class OAuthToken {

  /** Creates an empty OAuthToken instance. */
  public OAuthToken() {}

  @JsonProperty("access_token")
  private String accessToken;

  @JsonProperty("refresh_token")
  private String refreshToken;

  @JsonProperty("token_type")
  private String tokenType;

  @JsonProperty("apicp")
  private String apiControlPlane;

  @JsonProperty("appcp")
  private String appControlPlane;

  @JsonProperty("subdomain")
  private String subdomain;

  @JsonProperty("expires_in")
  private Long expiresIn;

  @JsonProperty("expires_at")
  private Instant expiresAt;

  /**
   * Returns the access token.
   *
   * @return the access token
   */
  public String getAccessToken() {
    return accessToken;
  }

  /**
   * Sets the access token.
   *
   * @param accessToken OAuth access token
   */
  public void setAccessToken(String accessToken) {
    this.accessToken = accessToken;
  }

  /**
   * Returns the refresh token.
   *
   * @return the refresh token
   */
  public String getRefreshToken() {
    return refreshToken;
  }

  /**
   * Sets the refresh token.
   *
   * @param refreshToken OAuth refresh token, or {@code null} when unavailable
   */
  public void setRefreshToken(String refreshToken) {
    this.refreshToken = refreshToken;
  }

  /**
   * Returns the token type.
   *
   * @return the token type
   */
  public String getTokenType() {
    return tokenType;
  }

  /**
   * Sets the token type.
   *
   * @param tokenType token type
   */
  public void setTokenType(String tokenType) {
    this.tokenType = tokenType;
  }

  /**
   * Returns the api control plane.
   *
   * @return the api control plane
   */
  public String getApiControlPlane() {
    return apiControlPlane;
  }

  /**
   * Sets the api control plane.
   *
   * @param apiControlPlane OAuth control-plane hostname
   */
  public void setApiControlPlane(String apiControlPlane) {
    this.apiControlPlane = apiControlPlane;
  }

  /**
   * Returns the app control plane.
   *
   * @return the app control plane
   */
  public String getAppControlPlane() {
    return appControlPlane;
  }

  /**
   * Sets the app control plane.
   *
   * @param appControlPlane app control plane
   */
  public void setAppControlPlane(String appControlPlane) {
    this.appControlPlane = appControlPlane;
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
   * Sets the subdomain.
   *
   * @param subdomain tenant subdomain
   */
  public void setSubdomain(String subdomain) {
    this.subdomain = subdomain;
  }

  /**
   * Returns the expires in.
   *
   * @return the expires in
   */
  public Long getExpiresIn() {
    return expiresIn;
  }

  /**
   * Sets the expires in.
   *
   * @param expiresIn expires in
   */
  public void setExpiresIn(Long expiresIn) {
    this.expiresIn = expiresIn;
  }

  /**
   * Returns the expires at.
   *
   * @return the expires at
   */
  public Instant getExpiresAt() {
    return expiresAt;
  }

  /**
   * Sets the expires at.
   *
   * @param expiresAt expires at
   */
  public void setExpiresAt(Instant expiresAt) {
    this.expiresAt = expiresAt;
  }

  /**
   * Computes the absolute expiration timestamp from the current clock time and the {@code
   * expires_in} value.
   */
  public void computeExpiresAt() {
    if (expiresIn != null) {
      this.expiresAt = Instant.now().plusSeconds(expiresIn);
    }
  }

  /**
   * Returns {@code true} when the token expiration timestamp is known and already in the past.
   *
   * @return {@code true} when the token has expired or has no expiry time
   */
  public boolean isExpired() {
    return expiresAt != null && Instant.now().isAfter(expiresAt);
  }

  /**
   * Returns {@code true} when the token will expire within the supplied buffer duration.
   *
   * @param buffer time before expiry within which the token is treated as expiring
   * @return {@code true} when expiry is within the buffer
   */
  public boolean isExpiringSoon(Duration buffer) {
    if (expiresAt == null) {
      return false;
    }
    return Instant.now().plus(buffer).isAfter(expiresAt);
  }
}
