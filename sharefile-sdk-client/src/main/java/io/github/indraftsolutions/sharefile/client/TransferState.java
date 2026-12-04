package io.github.indraftsolutions.sharefile.client;

/** Current lifecycle state for an upload or download transfer. */
public enum TransferState {
  /** The transfer has not started. */
  PENDING,
  /** The transfer is running. */
  IN_PROGRESS,
  /** The transfer completed successfully. */
  COMPLETED,
  /** The transfer failed. */
  FAILED,
  /** The transfer was cancelled. */
  CANCELLED
}
