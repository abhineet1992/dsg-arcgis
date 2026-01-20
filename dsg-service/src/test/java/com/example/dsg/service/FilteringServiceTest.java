
package com.example.dsg.service;

import com.example.dsg.service.domain.Trace;
import com.example.dsg.service.service.FilteringService;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;

public class FilteringServiceTest {
  @Test
  void normalizeAndClip_shouldNotExplode() {
    var svc = new FilteringService();
    var t = new Trace(Arrays.asList(0.0, 10.0, -10.0, 1.0, -1.0), 2.0);
    var out = svc.normalizeAndClip(t, 2.0);
    assertEquals(t.samples().size(), out.samples().size());
  }
}
