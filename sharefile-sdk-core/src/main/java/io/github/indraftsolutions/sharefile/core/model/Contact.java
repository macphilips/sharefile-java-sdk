package io.github.indraftsolutions.sharefile.core.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

/**
 * Represents a ShareFile contact.
 *
 * <p>See {@code docs/API_REFERENCE.md}, sections 13.13.
 */
@Getter
@Setter
public class Contact extends ODataEntity {

  /** Creates an empty Contact instance. */
  public Contact() {}

  /** Contact email address. */
  @JsonProperty("Email")
  private String email;

  /** Contact first name. */
  @JsonProperty("FirstName")
  private String firstName;

  /** Contact last name. */
  @JsonProperty("LastName")
  private String lastName;

  /** Contact company. */
  @JsonProperty("Company")
  private String company;
}
