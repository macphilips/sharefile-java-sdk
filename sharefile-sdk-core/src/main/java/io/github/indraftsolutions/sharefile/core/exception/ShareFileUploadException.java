package io.github.indraftsolutions.sharefile.core.exception;

import lombok.Getter;

/** Thrown when a file upload fails. */
@Getter
public class ShareFileUploadException extends ShareFileTransferException {

  /** The whether the upload can be resumed. */
  private final boolean resumable;

  /** The last successfully uploaded chunk index. */
  private final int lastSuccessfulChunkIndex;

  /** The number of bytes transferred before failure. */
  private final long bytesTransferred;

  /**
   * Creates a ShareFileUploadException with the supplied failure details.
   *
   * @param message description of the failure
   * @param resumable whether the failed upload can be resumed
   * @param lastSuccessfulChunkIndex index of the last successful chunk, or -1 when none completed
   * @param bytesTransferred number of bytes transferred
   */
  public ShareFileUploadException(
      String message, boolean resumable, int lastSuccessfulChunkIndex, long bytesTransferred) {
    super(message);
    this.resumable = resumable;
    this.lastSuccessfulChunkIndex = lastSuccessfulChunkIndex;
    this.bytesTransferred = bytesTransferred;
  }

  /**
   * Creates a ShareFileUploadException with the supplied failure details.
   *
   * @param message description of the failure
   * @param cause underlying cause
   * @param resumable whether the failed upload can be resumed
   * @param lastSuccessfulChunkIndex index of the last successful chunk, or -1 when none completed
   * @param bytesTransferred number of bytes transferred
   */
  public ShareFileUploadException(
      String message,
      Throwable cause,
      boolean resumable,
      int lastSuccessfulChunkIndex,
      long bytesTransferred) {
    super(message, cause);
    this.resumable = resumable;
    this.lastSuccessfulChunkIndex = lastSuccessfulChunkIndex;
    this.bytesTransferred = bytesTransferred;
  }
}
