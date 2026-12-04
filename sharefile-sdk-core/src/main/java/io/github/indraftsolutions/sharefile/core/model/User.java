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

/** Represents a ShareFile user entity. */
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

  @JsonProperty("Email")
  private String email;

  @JsonProperty("FirstName")
  private String firstName;

  @JsonProperty("LastName")
  private String lastName;

  @JsonProperty("Company")
  private String company;

  @JsonProperty("DefaultZone")
  private Zone defaultZone;

  @JsonProperty("Security")
  private UserSecurity security;

  @JsonProperty("Preferences")
  private UserPreferences preferences;

  @JsonProperty("Roles")
  private List<String> roles;
}
