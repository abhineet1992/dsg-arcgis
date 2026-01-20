
package com.example.dsg.desktop;

import com.example.dsg.desktop.esri.ArcGisClient;
import com.example.dsg.desktop.service.DsgServiceClient;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.Objects;
import java.util.Properties;

public class MainApp extends Application {
  @Override
  public void start(Stage stage) throws Exception {
    Properties props = new Properties();
    props.load(Objects.requireNonNull(getClass().getResourceAsStream("/app.properties")));

    String apiKey = props.getProperty("arcgis.apiKey");
    String featureUrl = props.getProperty("arcgis.featureServiceUrl");
    String serviceBase = props.getProperty("dsg.serviceBaseUrl", "http://localhost:8080");
    String apiKeyHeader = props.getProperty("dsg.apiKey", "dev-key");

    FXMLLoader loader = new FXMLLoader(getClass().getResource("/main.fxml"));
    var root = loader.load();

    var controller = loader.getController();
    controller.init(new ArcGisClient(apiKey),
                    new DsgServiceClient(serviceBase, apiKeyHeader),
                    featureUrl);

    stage.setTitle("DSG Desktop Practice");
    stage.setScene(new Scene(root, 1200, 800));
    stage.show();
  }

  public static void main(String[] args) { launch(); }
}
