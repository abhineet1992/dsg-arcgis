
package com.example.dsg.desktop.esri;

import com.esri.arcgisruntime.ArcGISRuntimeEnvironment;
import com.esri.arcgisruntime.mapping.ArcGISMap;
import com.esri.arcgisruntime.mapping.BasemapStyle;
import com.esri.arcgisruntime.mapping.view.MapView;
import com.esri.arcgisruntime.security.TokenCredential;
import com.esri.arcgisruntime.security.UserCredential;
import com.esri.arcgisruntime.layers.FeatureLayer;
import com.esri.arcgisruntime.data.ServiceFeatureTable;

public class ArcGisClient {

  public ArcGisClient(String apiKey) {
    ArcGISRuntimeEnvironment.setApiKey(apiKey);
  }

  public MapView createMapWithFeatureLayer(String featureServiceUrl, String token, String user, String pass) {
    MapView mapView = new MapView();
    ArcGISMap map = new ArcGISMap(BasemapStyle.ARCGIS_TOPOGRAPHIC);
    mapView.setMap(map);

    ServiceFeatureTable table = new ServiceFeatureTable(featureServiceUrl);

    if (token != null && !token.isBlank()) {
      TokenCredential cred = new TokenCredential(token, null, null);
      table.setCredential(cred);
    } else if (user != null && pass != null) {
      UserCredential cred = new UserCredential(user, pass);
      table.setCredential(cred);
    }

    FeatureLayer layer = new FeatureLayer(table);
    map.getOperationalLayers().add(layer);
    return mapView;
  }
}
