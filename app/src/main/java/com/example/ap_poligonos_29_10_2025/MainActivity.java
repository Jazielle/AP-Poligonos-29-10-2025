package com.example.ap_poligonos_29_10_2025;

import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptor;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PolygonOptions;

public class MainActivity extends AppCompatActivity implements OnMapReadyCallback {
    private GoogleMap myMap;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager().findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);
    }
    @Override
    public void onMapReady(GoogleMap googleMap){
        myMap = googleMap;
        LatLng santacruz = new LatLng(-17.79524859769673, -63.09983395934382);
        myMap.moveCamera(CameraUpdateFactory.newLatLngZoom(santacruz,20));

        LatLng punto1 = new LatLng(-17.75723354313732, -63.154280718954006);
        LatLng punto2 = new LatLng(-17.810065242034245, -63.15925975818524);
        LatLng punto3 = new LatLng(-17.81074261184541, -63.208816477669075);
        LatLng punto4 = new LatLng(-17.767813613789937, -63.20723740914971);

        PolygonOptions polygonOptions = new PolygonOptions()
                .add(punto1,punto2,punto3,punto4)
                .strokeColor(0xFFFF000)
                .fillColor(0xFFFF000)
                .strokeWidth(5);
        myMap.addPolygon(polygonOptions);

        agregarMarcador(punto1,"4toAnillo1");
        agregarMarcador(punto2,"4toAnillo2");
        agregarMarcador(punto3,"4toAnillo3");
        agregarMarcador(punto4,"4toAnillo4");

        MarkerOptions options = new MarkerOptions().position(santacruz).title("Mi casa");
        options.icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_AZURE));
        myMap.addMarker(options);

    }
    private void agregarMarcador(LatLng posicion, String titulo){
        myMap.addMarker(new MarkerOptions()
                .position(posicion)
                .title(titulo)
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_AZURE)));
    }
    @Override
    public void onPointerCaptureChanged(boolean hasCapture){
        super.onPointerCaptureChanged(hasCapture);
    }
}

