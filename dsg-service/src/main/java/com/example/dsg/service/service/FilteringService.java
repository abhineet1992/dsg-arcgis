
package com.example.dsg.service.service;

import com.example.dsg.service.domain.Trace;
import org.apache.commons.math3.stat.descriptive.DescriptiveStatistics;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class FilteringService {

  // Simple normalization and clipping by N standard deviations
  public Trace normalizeAndClip(Trace input, double clipStdDevs) {
    DescriptiveStatistics stats = new DescriptiveStatistics();
    for (double v : input.samples()) stats.addValue(v);
    double mean = stats.getMean();
    double std = stats.getStandardDeviation();
    List<Double> out = new ArrayList<>(input.samples().size());
    double limit = clipStdDevs * (std == 0 ? 1 : std);
    for (double v : input.samples()) {
      double nv = v - mean;
      if (nv > limit) nv = limit;
      if (nv < -limit) nv = -limit;
      out.add(std == 0 ? nv : nv / std);
    }
    return new Trace(out, input.sampleRateMs());
  }
}
