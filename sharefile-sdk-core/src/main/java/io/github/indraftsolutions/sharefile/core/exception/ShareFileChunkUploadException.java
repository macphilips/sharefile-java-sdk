package io.github.indraftsolutions.sharefile.core.exception;

import lombok.Getter;

/** Thrown when a single chunk upload fails after retries. */
@Getter
public class ShareFileChunkUploadException extends ShareFileUploadException {

  /** The failed chunk index. */
  private final int chunkIndex;

  /** The failed chunk byte offset. */
  private final long offset;

  /**
   * Creates a ShareFileChunkUploadException with the supplied failure details.
   *
   * @param message description of the failure
   * @param cause underlying cause
   * @param chunkIndex index of the failed chunk
   * @param offset byte offset of the failed chunk
   * @param lastSuccessfulChunkIndex index of the last successful chunk, or -1 when none completed
   * @param bytesTransferred number of bytes transferred
   */
  public ShareFileChunkUploadException(
      String message,
      Throwable cause,
      int chunkIndex,
      long offset,
      int lastSuccessfulChunkIndex,
      long bytesTransferred) {
    super(message, cause, true, lastSuccessfulChunkIndex, bytesTransferred);
    this.chunkIndex = chunkIndex;
    this.offset = offset;
  }
}
