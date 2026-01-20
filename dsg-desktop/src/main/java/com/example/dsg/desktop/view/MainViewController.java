
package com.example.dsg.desktop.view;

import com.example.dsg.desktop.esri.ArcGisClient;
import com.example.dsg.desktop.service.DsgServiceClient;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;
import com.esri.arcgisruntime.mapping.view.MapView;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class MainViewController {
  @FXML private TextField samplesField;
  @FXML private TextField clipField;
  @FXML private TextArea outputArea;
  @FXML private StackPane mapContainer;
  @FXML private Button normalizeBtn;

  private DsgServiceClient svc;

  public void init(ArcGisClient arc, DsgServiceClient svc, String featureUrl) {
    this.svc = svc;
    MapView mv = arc.createMapWithFeatureLayer(featureUrl, null, null, null);
    mapContainer.getChildren().add(mv);
  }

  @FXML
  public void onNormalize() {
    try {
      List<Double> samples = Arrays.stream(samplesField.getText().split(","))
          .map(String::trim).filter(s -> !s.isBlank()).map(Double::parseDouble).toList();
      double clip = Double.parseDouble(clipField.getText().isBlank() ? "3.0" : clipField.getText());
      List<Double> result = svc.normalizeClip(samples, 2.0, clip);
      outputArea.setText("Normalized/Clipped:
" + result);
    } catch (IOException ex) {
      outputArea.setText("Service error: " + ex.getMessage());
    } catch (Exception e) {
      outputArea.setText("Input error: " + e.getMessage());
    }
  }
}
