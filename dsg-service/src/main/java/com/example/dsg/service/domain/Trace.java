
package com.example.dsg.service.domain;

import java.util.List;

public record Trace(List<Double> samples, double sampleRateMs) {}
