package com.helphands;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

class ApiControllerValidationTest {

  private static ValidatorFactory factory;
  private static Validator validator;

  @BeforeAll
  static void setUpValidator() {
    factory = Validation.buildDefaultValidatorFactory();
    validator = factory.getValidator();
  }

  @AfterAll
  static void tearDownValidator() {
    if (factory != null) {
      factory.close();
    }
  }

  @Test
  void registerAcceptsValidVolunteer() {
    var req = new ApiController.Register(
        "Sample User", "sample@example.com", "Password123", "Austin, TX", "volunteer");
    assertTrue(validator.validate(req).isEmpty());
  }

  @Test
  void registerRejectsShortPasswordAndInvalidRole() {
    var req = new ApiController.Register(
        "", "not-an-email", "short", "Austin, TX", "admin");
    assertFalse(validator.validate(req).isEmpty());
  }

  @Test
  void statusAcceptsAllowedValuesAndRejectsUnknown() {
    assertTrue(validator.validate(new ApiController.Status("In Review")).isEmpty());
    assertTrue(validator.validate(new ApiController.Status("Active")).isEmpty());
    assertTrue(validator.validate(new ApiController.Status("Completed")).isEmpty());
    assertTrue(validator.validate(new ApiController.Status("Rejected")).isEmpty());
    assertFalse(validator.validate(new ApiController.Status("Archived")).isEmpty());
  }

  @Test
  void noteEnforcesMaxLength() {
    assertTrue(validator.validate(new ApiController.Note("x".repeat(1000))).isEmpty());
    assertFalse(validator.validate(new ApiController.Note("x".repeat(1001))).isEmpty());
  }

  @Test
  void newRequestRequiresNonBlankFields() {
    var valid = new ApiController.NewRequest(
        "Food packing", "Food Relief", "Sort crates on Saturday", "Austin, TX", "High");
    assertTrue(validator.validate(valid).isEmpty());

    var invalid = new ApiController.NewRequest("", "Food Relief", "", "Austin, TX", "High");
    assertFalse(validator.validate(invalid).isEmpty());
  }
}
