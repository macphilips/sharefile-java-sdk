package io.github.indraftsolutions.sharefile.core.odata;

/** Sort direction for OData {@code $orderby} clauses. */
public enum SortDirection {
  /** Sorts in ascending order. */
  ASC("asc"),
  /** Sorts in descending order. */
  DESC("desc");

  private final String odataValue;

  SortDirection(String odataValue) {
    this.odataValue = odataValue;
  }

  /**
   * Returns the OData representation ({@code "asc"} or {@code "desc"}).
   *
   * @return the OData sort direction
   */
  public String toOData() {
    return odataValue;
  }
}
