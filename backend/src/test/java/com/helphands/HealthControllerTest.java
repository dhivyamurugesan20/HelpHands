package com.helphands;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.Map;
import org.junit.jupiter.api.Test;

class HealthControllerTest {

  @Test
  void healthReturnsUpAndServiceMetadata() {
    HealthController controller = new HealthController();
    Map<String, Object> body = controller.health();

    assertEquals("UP", body.get("status"));
    assertEquals("helphands-backend", body.get("service"));
    assertNotNull(body.get("timestamp"));
  }
}
