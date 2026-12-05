package io.github.indraftsolutions.sharefile.core.exception;

/** Thrown when JSON serialization or deserialization fails. */
public class ShareFileSerializationException extends ShareFileException {

  /**
   * Creates a ShareFileSerializationException with the supplied failure details.
   *
   * @param message description of the failure
   */
  public ShareFileSerializationException(String message) {
    super(message);
  }

  /**
   * Creates a ShareFileSerializationException with the supplied failure details.
   *
   * @param message description of the failure
   * @param cause underlying cause
   */
  public ShareFileSerializationException(String message, Throwable cause) {
    super(message, cause);
  }
}
