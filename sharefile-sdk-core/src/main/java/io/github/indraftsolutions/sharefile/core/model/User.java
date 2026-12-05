package io.github.indraftsolutions.sharefile.core.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonTypeInfo.As;
import com.fasterxml.jackson.databind.annotation.JsonTypeIdResolver;
import io.github.indraftsolutions.sharefile.core.jackson.ODataTypeResolver;
import io.github.indraftsolutions.sharefile.core.model.response.UserPreferences;
import io.github.indraftsolutions.sharefile.core.model.response.UserSecurity;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

/**
 * Represents a ShareFile user entity.
 *
 * <p>Property definitions: {@code docs/API_REFERENCE.md}, section 13.3.
 */
@JsonTypeInfo(
    use = JsonTypeInfo.Id.CUSTOM,
    include = As.EXISTING_PROPERTY,
    property = "odata.type",
    visible = true,
    defaultImpl = User.class)
@JsonTypeIdResolver(ODataTypeResolver.class)
@Getter
@Setter
public class User extends ODataEntity {

  /** Creates an empty User instance. */
  public User() {}

  /** Primary email. */
  @JsonProperty("Email")
  private String email;

  /** First name. */
  @JsonProperty("FirstName")
  private String firstName;

  /** Last name. */
  @JsonProperty("LastName")
  private String lastName;

  /** Company name. */
  @JsonProperty("Company")
  private String company;

  /** Default storage zone. */
  @JsonProperty("DefaultZone")
  private Zone defaultZone;

  /** Security settings. */
  @JsonProperty("Security")
  private UserSecurity security;

  /** User preferences. */
  @JsonProperty("Preferences")
  private UserPreferences preferences;

  /** Assigned roles. */
  @JsonProperty("Roles")
  private List<String> roles;
}
