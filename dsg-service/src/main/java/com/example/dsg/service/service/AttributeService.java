
package com.example.dsg.service.service;

import com.example.dsg.service.domain.Trace;
import org.springframework.stereotype.Service;

@Service
public class AttributeService {
  // Simple average absolute amplitude as a placeholder
  public double instantaneousAmplitude(Trace trace) {
    double sum = 0.0;
    for (double v : trace.samples()) sum += Math.abs(v);
    return sum / (trace.samples().isEmpty() ? 1 : trace.samples().size());
  }
}
