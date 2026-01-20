
package com.example.dsg.service.api;

import com.example.dsg.service.domain.Trace;
import com.example.dsg.service.service.AttributeService;
import com.example.dsg.service.service.FilteringService;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/geophysics")
@Validated
public class GeophysicsController {

  private final FilteringService filtering;
  private final AttributeService attributes;

  public GeophysicsController(FilteringService filtering, AttributeService attributes) {
    this.filtering = filtering;
    this.attributes = attributes;
  }

  @PostMapping(value = "/filter/normalize-clip", consumes = MediaType.APPLICATION_JSON_VALUE)
  public Trace normalizeClip(@RequestBody Map<String, Object> body) {
    @SuppressWarnings("unchecked")
    var samples = (java.util.List<Number>) body.get("samples");
    double sr = ((Number) body.getOrDefault("sampleRateMs", 2.0)).doubleValue();
    double clip = ((Number) body.getOrDefault("clipStdDevs", 3.0)).doubleValue();
    var asDoubles = samples.stream().map(Number::doubleValue).toList();
    return filtering.normalizeAndClip(new Trace(asDoubles, sr), clip);
  }

  @PostMapping(value = "/attribute/inst-amp", consumes = MediaType.APPLICATION_JSON_VALUE)
  public Map<String, Object> instAmp(@RequestBody Map<String, Object> body) {
    @SuppressWarnings("unchecked")
    var samples = (java.util.List<Number>) body.get("samples");
    double sr = ((Number) body.getOrDefault("sampleRateMs", 2.0)).doubleValue();
    var asDoubles = samples.stream().map(Number::doubleValue).toList();
    double amp = attributes.instantaneousAmplitude(new Trace(asDoubles, sr));
    return Map.of("instantaneousAmplitude", amp);
  }
}
