package io.github.indraftsolutions.sharefile.core.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

/** Represents a ShareFile contact. */
@Getter
@Setter
public class Contact extends ODataEntity {

  /** Creates an empty Contact instance. */
  public Contact() {}

  @JsonProperty("Email")
  private String email;

  @JsonProperty("FirstName")
  private String firstName;

  @JsonProperty("LastName")
  private String lastName;

  @JsonProperty("Company")
  private String company;
}
