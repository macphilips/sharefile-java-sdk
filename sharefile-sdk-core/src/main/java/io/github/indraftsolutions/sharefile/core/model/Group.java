package io.github.indraftsolutions.sharefile.core.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

/**
 * Represents a ShareFile group and its associated contacts.
 *
 * <p>Property definitions: {@code docs/API_REFERENCE.md}, section 13.6.
 */
@Getter
@Setter
public class Group extends ODataEntity {

  /** Creates an empty Group instance. */
  public Group() {}

  /** Group name. */
  @JsonProperty("Name")
  private String name;

  /** Shared/distribution group. */
  @JsonProperty("IsShared")
  private Boolean isShared;

  /** Group members. */
  @JsonProperty("Contacts")
  private List<Contact> contacts;
}
