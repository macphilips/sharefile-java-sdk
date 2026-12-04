package io.github.indraftsolutions.sharefile.client;

import io.github.indraftsolutions.sharefile.core.model.enums.DlpStatus;
import io.github.indraftsolutions.sharefile.core.model.enums.ItemOrderingMode;
import io.github.indraftsolutions.sharefile.core.model.enums.TreeMode;
import io.github.indraftsolutions.sharefile.core.odata.ODataQuery;
import java.time.Instant;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/** Item-specific query model that merges OData and ShareFile non-OData parameters. */
public final class ItemQuery {

  private final ODataQuery odataQuery;
  private final Map<String, String> params;

  private ItemQuery(Builder builder) {
    this.odataQuery = builder.odataQuery;
    this.params = Collections.unmodifiableMap(new LinkedHashMap<>(builder.params));
  }

  /**
   * Creates a new item-query builder.
   *
   * @return a new builder
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * Returns an empty item query.
   *
   * @return an empty query
   */
  public static ItemQuery empty() {
    return builder().build();
  }

  /**
   * Returns all query parameters, with OData parameters first.
   *
   * @return the query parameters
   */
  public Map<String, String> toQueryParams() {
    LinkedHashMap<String, String> merged = new LinkedHashMap<>();
    if (odataQuery != null && !odataQuery.isEmpty()) {
      merged.putAll(odataQuery.toQueryParams());
    }
    merged.putAll(params);
    return Collections.unmodifiableMap(merged);
  }

  /**
   * Returns whether the query is empty.
   *
   * @return {@code true} when no query parameters are set
   */
  public boolean isEmpty() {
    return (odataQuery == null || odataQuery.isEmpty()) && params.isEmpty();
  }

  String getParam(String name) {
    return params.get(name);
  }

  /** Mutable builder for {@link ItemQuery}. */
  public static final class Builder {

    private ODataQuery odataQuery = ODataQuery.empty();
    private final LinkedHashMap<String, String> params = new LinkedHashMap<>();

    private Builder() {}

    /**
     * Sets the odata.
     *
     * @param odataQuery odata query
     * @return this builder
     */
    public Builder odata(ODataQuery odataQuery) {
      this.odataQuery = Objects.requireNonNull(odataQuery, "odataQuery must not be null");
      return this;
    }

    /**
     * Sets the include deleted.
     *
     * @param includeDeleted include deleted; {@code null} removes this parameter
     * @return this builder
     */
    public Builder includeDeleted(Boolean includeDeleted) {
      return booleanParam("includeDeleted", includeDeleted);
    }

    /**
     * Sets the ordering mode.
     *
     * @param orderingMode ordering mode; {@code null} removes this parameter
     * @return this builder
     */
    public Builder orderingMode(ItemOrderingMode orderingMode) {
      return enumParam("orderingMode", orderingMode == null ? null : orderingMode.getValue());
    }

    /**
     * Sets the tree mode.
     *
     * @param treeMode tree mode; {@code null} removes this parameter
     * @return this builder
     */
    public Builder treeMode(TreeMode treeMode) {
      return enumParam("treemode", treeMode == null ? null : treeMode.getValue());
    }

    /**
     * Sets the source id.
     *
     * @param sourceId source id; {@code null} removes this parameter
     * @return this builder
     */
    public Builder sourceId(String sourceId) {
      return stringParam("sourceId", sourceId);
    }

    /**
     * Sets the can create root folder.
     *
     * @param canCreateRootFolder can create root folder; {@code null} removes this parameter
     * @return this builder
     */
    public Builder canCreateRootFolder(Boolean canCreateRootFolder) {
      return booleanParam("canCreateRootFolder", canCreateRootFolder);
    }

    /**
     * Sets the file box.
     *
     * @param fileBox file box; {@code null} removes this parameter
     * @return this builder
     */
    public Builder fileBox(Boolean fileBox) {
      return booleanParam("fileBox", fileBox);
    }

    /**
     * Sets the redirect.
     *
     * @param redirect redirect; {@code null} removes this parameter
     * @return this builder
     */
    public Builder redirect(Boolean redirect) {
      return booleanParam("redirect", redirect);
    }

    /**
     * Sets the include all versions.
     *
     * @param includeAllVersions include all versions; {@code null} removes this parameter
     * @return this builder
     */
    public Builder includeAllVersions(Boolean includeAllVersions) {
      return booleanParam("includeAllVersions", includeAllVersions);
    }

    /**
     * Sets the size.
     *
     * @param size size; {@code null} removes this parameter
     * @return this builder
     */
    public Builder size(Integer size) {
      return intParam("size", size);
    }

    /**
     * Sets the path.
     *
     * @param path path; {@code null} removes this parameter
     * @return this builder
     */
    public Builder path(String path) {
      return stringParam("path", path);
    }

    /**
     * Sets the query.
     *
     * @param query query; {@code null} removes this parameter
     * @return this builder
     */
    public Builder query(String query) {
      return stringParam("query", query);
    }

    /**
     * Sets the max results.
     *
     * @param maxResults max results; {@code null} removes this parameter
     * @return this builder
     */
    public Builder maxResults(Integer maxResults) {
      return intParam("maxResults", maxResults);
    }

    /**
     * Sets the skip.
     *
     * @param skip skip; {@code null} removes this parameter
     * @return this builder
     */
    public Builder skip(Integer skip) {
      return intParam("skip", skip);
    }

    /**
     * Sets the home folder only.
     *
     * @param homeFolderOnly home folder only; {@code null} removes this parameter
     * @return this builder
     */
    public Builder homeFolderOnly(Boolean homeFolderOnly) {
      return booleanParam("homeFolderOnly", homeFolderOnly);
    }

    /**
     * Sets the user id.
     *
     * @param userId user id; {@code null} removes this parameter
     * @return this builder
     */
    public Builder userId(String userId) {
      return stringParam("userid", userId);
    }

    /**
     * Sets the zone.
     *
     * @param zone zone; {@code null} removes this parameter
     * @return this builder
     */
    public Builder zone(String zone) {
      return stringParam("zone", zone);
    }

    /**
     * Sets the status.
     *
     * @param status status; {@code null} removes this parameter
     * @return this builder
     */
    public Builder status(DlpStatus status) {
      return enumParam("status", status == null ? null : status.getValue());
    }

    /**
     * Sets the end date.
     *
     * @param endDate end date; {@code null} removes this parameter
     * @return this builder
     */
    public Builder endDate(Instant endDate) {
      return stringParam("enddate", endDate == null ? null : endDate.toString());
    }

    /**
     * Sets a non-OData query parameter; a null value removes the parameter.
     *
     * @param name name
     * @param value value
     * @return this builder
     */
    public Builder param(String name, String value) {
      validateParamName(name);
      if (value == null) {
        params.remove(name);
      } else {
        params.put(name, value);
      }
      return this;
    }

    /**
     * Builds the configured ItemQuery.
     *
     * @return the configured instance
     */
    public ItemQuery build() {
      return new ItemQuery(this);
    }

    private Builder booleanParam(String name, Boolean value) {
      return param(name, value == null ? null : value.toString());
    }

    private Builder intParam(String name, Integer value) {
      return param(name, value == null ? null : value.toString());
    }

    private Builder stringParam(String name, String value) {
      return param(name, value);
    }

    private Builder enumParam(String name, String value) {
      return param(name, value);
    }

    private static void validateParamName(String name) {
      Objects.requireNonNull(name, "name must not be null");
      if (name.isBlank()) {
        throw new IllegalArgumentException("name must not be blank");
      }
      if (name.startsWith("$")) {
        throw new IllegalArgumentException(
            "Custom Item query params must not start with '$': " + name);
      }
    }
  }
}
