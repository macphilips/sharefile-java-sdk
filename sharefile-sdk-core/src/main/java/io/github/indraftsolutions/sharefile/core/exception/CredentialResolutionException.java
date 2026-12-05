package io.github.indraftsolutions.sharefile.core.exception;

/** Thrown when a {@code CredentialProvider} fails to resolve credentials. */
public class CredentialResolutionException extends ShareFileAuthenticationException {

  /**
   * Creates a CredentialResolutionException with the supplied failure details.
   *
   * @param message description of the failure
   */
  public CredentialResolutionException(String message) {
    super(message);
  }

  /**
   * Creates a CredentialResolutionException with the supplied failure details.
   *
   * @param message description of the failure
   * @param cause underlying cause
   */
  public CredentialResolutionException(String message, Throwable cause) {
    super(message, cause);
  }
}
