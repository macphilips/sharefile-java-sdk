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

/**
 * Item-specific query model that merges OData and ShareFile non-OData parameters.
 *
 * <p>Parameters are endpoint-specific; see {@code docs/API_REFERENCE.md}, section 3. Only set
 * parameters documented for the target endpoint. Unset parameters are omitted so the API applies
 * its defaults. This model does not validate which parameters an endpoint accepts.
 */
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
     * Sets OData query options to merge with endpoint-specific parameters.
     *
     * @param odataQuery odata query
     * @return this builder
     */
    public Builder odata(ODataQuery odataQuery) {
      this.odataQuery = Objects.requireNonNull(odataQuery, "odataQuery must not be null");
      return this;
    }

    /**
     * Sets {@code includeDeleted} for item lookup, Children, Stream, or Download.
     *
     * <p>For Stream this includes expired versions; for Download it includes archived items and
     * requires administrator privileges.
     *
     * @param includeDeleted include deleted; {@code null} removes this parameter
     * @return this builder
     */
    public Builder includeDeleted(Boolean includeDeleted) {
      return booleanParam("includeDeleted", includeDeleted);
    }

    /**
     * Sets {@code orderingMode} for Children; the API default is {@code FoldersFirst}.
     *
     * @param orderingMode ordering mode; {@code null} removes this parameter
     * @return this builder
     */
    public Builder orderingMode(ItemOrderingMode orderingMode) {
      return enumParam("orderingMode", orderingMode == null ? null : orderingMode.getValue());
    }

    /**
     * Sets the required {@code treemode} for TreeView (Copy, Move, or Manage).
     *
     * @param treeMode tree mode; {@code null} removes this parameter
     * @return this builder
     */
    public Builder treeMode(TreeMode treeMode) {
      return enumParam("treemode", treeMode == null ? null : treeMode.getValue());
    }

    /**
     * Sets the optional {@code sourceId} for TreeView.
     *
     * @param sourceId source id; {@code null} removes this parameter
     * @return this builder
     */
    public Builder sourceId(String sourceId) {
      return stringParam("sourceId", sourceId);
    }

    /**
     * Sets whether TreeView allows root folder creation ({@code canCreateRootFolder}).
     *
     * @param canCreateRootFolder can create root folder; {@code null} removes this parameter
     * @return this builder
     */
    public Builder canCreateRootFolder(Boolean canCreateRootFolder) {
      return booleanParam("canCreateRootFolder", canCreateRootFolder);
    }

    /**
     * Sets the optional {@code fileBox} parameter for TreeView.
     *
     * @param fileBox file box; {@code null} removes this parameter
     * @return this builder
     */
    public Builder fileBox(Boolean fileBox) {
      return booleanParam("fileBox", fileBox);
    }

    /**
     * Sets {@code redirect}: true requests HTTP 302; false requests a JSON specification.
     *
     * <p>Use false with SDK methods that deserialize DownloadSpecification or Redirection.
     *
     * @param redirect redirect; {@code null} removes this parameter
     * @return this builder
     */
    public Builder redirect(Boolean redirect) {
      return booleanParam("redirect", redirect);
    }

    /**
     * Sets {@code includeAllVersions} to include old file versions in folder downloads.
     *
     * @param includeAllVersions include all versions; {@code null} removes this parameter
     * @return this builder
     */
    public Builder includeAllVersions(Boolean includeAllVersions) {
      return booleanParam("includeAllVersions", includeAllVersions);
    }

    /**
     * Sets thumbnail {@code size} in pixels: 75 (API default) or 600.
     *
     * @param size size; {@code null} removes this parameter
     * @return this builder
     */
    public Builder size(Integer size) {
      return intParam("size", size);
    }

    /**
     * Sets the required {@code path} for ByPath; absolute for collection lookup, relative for
     * lookup under an item.
     *
     * @param path path; {@code null} removes this parameter
     * @return this builder
     */
    public Builder path(String path) {
      return stringParam("path", path);
    }

    /**
     * Sets the required search text ({@code query}) for Search.
     *
     * @param query query; {@code null} removes this parameter
     * @return this builder
     */
    public Builder query(String query) {
      return stringParam("query", query);
    }

    /**
     * Sets {@code maxResults} for Search; the folder search API default is 50.
     *
     * @param maxResults max results; {@code null} removes this parameter
     * @return this builder
     */
    public Builder maxResults(Integer maxResults) {
      return intParam("maxResults", maxResults);
    }

    /**
     * Sets {@code skip} for Search; the folder search API default is zero. This is distinct from
     * the OData {@code $skip} option.
     *
     * @param skip skip; {@code null} removes this parameter
     * @return this builder
     */
    public Builder skip(Integer skip) {
      return intParam("skip", skip);
    }

    /**
     * Sets {@code homeFolderOnly} for global Search.
     *
     * @param homeFolderOnly home folder only; {@code null} removes this parameter
     * @return this builder
     */
    public Builder homeFolderOnly(Boolean homeFolderOnly) {
      return booleanParam("homeFolderOnly", homeFolderOnly);
    }

    /**
     * Sets the required {@code userid} for UserDeletedItems.
     *
     * @param userId user id; {@code null} removes this parameter
     * @return this builder
     */
    public Builder userId(String userId) {
      return stringParam("userid", userId);
    }

    /**
     * Sets the optional {@code zone} filter for UserDeletedItems or ByDlpStatus.
     *
     * @param zone zone; {@code null} removes this parameter
     * @return this builder
     */
    public Builder zone(String zone) {
      return stringParam("zone", zone);
    }

    /**
     * Sets the required DLP {@code status} for ByDlpStatus.
     *
     * @param status status; {@code null} removes this parameter
     * @return this builder
     */
    public Builder status(DlpStatus status) {
      return enumParam("status", status == null ? null : status.getValue());
    }

    /**
     * Sets the optional creation-date filter {@code enddate} for ByDlpStatus.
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
