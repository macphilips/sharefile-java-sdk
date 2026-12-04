package io.github.indraftsolutions.sharefile.core.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/**
 * Represents an OData collection response containing items and paging metadata.
 *
 * @param <T> the entity type contained in the feed
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ODataFeed<T> implements Iterable<T> {

  /** Creates an empty ODataFeed instance. */
  public ODataFeed() {}

  @JsonProperty("odata.metadata")
  private String metadata;

  @JsonProperty("odata.count")
  private Integer count;

  @JsonProperty("odata.nextLink")
  private String nextLink;

  @JsonProperty("value")
  private List<T> value;

  /**
   * Returns the metadata.
   *
   * @return the metadata
   */
  public String getMetadata() {
    return metadata;
  }

  /**
   * Sets the metadata.
   *
   * @param metadata metadata
   */
  public void setMetadata(String metadata) {
    this.metadata = metadata;
  }

  /**
   * Returns the count.
   *
   * @return the count
   */
  public Integer getCount() {
    return count;
  }

  /**
   * Sets the count.
   *
   * @param count count
   */
  public void setCount(Integer count) {
    this.count = count;
  }

  /**
   * Returns the next link.
   *
   * @return the next link
   */
  public String getNextLink() {
    return nextLink;
  }

  /**
   * Sets the next link.
   *
   * @param nextLink next link
   */
  public void setNextLink(String nextLink) {
    this.nextLink = nextLink;
  }

  /**
   * Returns the ShareFile wire value.
   *
   * @return the entities in this page
   */
  public List<T> getValue() {
    return value;
  }

  /**
   * Sets the value.
   *
   * @param value value
   */
  public void setValue(List<T> value) {
    this.value = value;
  }

  /**
   * Returns {@code true} when the feed exposes an OData next-page link.
   *
   * @return {@code true} when a next-page link is present
   */
  public boolean hasNextPage() {
    return nextLink != null && !nextLink.isEmpty();
  }

  /**
   * Returns the items in this feed, or an empty list when no items were returned.
   *
   * @return the item list
   */
  public List<T> getItems() {
    return value != null ? value : Collections.emptyList();
  }

  @Override
  public Iterator<T> iterator() {
    return getItems().iterator();
  }
}
