package com.example.ac_googlemapsbasicmap;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

public class MainActivity extends AppCompatActivity implements OnMapReadyCallback {

    private GoogleMap myMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        SupportMapFragment mapFragment =
                (SupportMapFragment) getSupportFragmentManager().findFragmentById(R.id.map);
        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        }
    }

    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {
        myMap = googleMap;


        LatLng santaCruzCentro = new LatLng(-17.78629, -63.18117);
        myMap.moveCamera(CameraUpdateFactory.newLatLngZoom(santaCruzCentro, 12f));


        myMap.getUiSettings().setZoomControlsEnabled(true);
        myMap.getUiSettings().setMapToolbarEnabled(true);

        // ------- 1er nivel (ROJO) -------
        // Casa de mis padres
        LatLng casaPadres = new LatLng(-17.7705, -63.1960);
        MarkerOptions mkPadres = new MarkerOptions()
                .position(casaPadres)
                .title("Casa de mis padres")
                .snippet("Familia: 1er nivel")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_RED));
        myMap.addMarker(mkPadres); // MISMA FORMA de añadir marker

        // Mi casa
        LatLng miCasa = new LatLng(-17.8002, -63.1708);
        MarkerOptions mkMiCasa = new MarkerOptions()
                .position(miCasa)
                .title("Mi casa")
                .snippet("Familia: 1er nivel")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_RED));
        myMap.addMarker(mkMiCasa);

        // ------- 2do nivel (AZUL) -------
        // Casa de mis abuelos
        LatLng casaAbuelos = new LatLng(-17.7815, -63.2103);
        MarkerOptions mkAbuelos = new MarkerOptions()
                .position(casaAbuelos)
                .title("Casa de mis abuelos")
                .snippet("Familia: 2do nivel")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_AZURE));
        myMap.addMarker(mkAbuelos);

        // Casa de mi tío Carlos
        LatLng casaTioCarlos = new LatLng(-17.8201, -63.1852);
        MarkerOptions mkTioCarlos = new MarkerOptions()
                .position(casaTioCarlos)
                .title("Casa de mi tío Carlos")
                .snippet("Familia: 2do nivel")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_AZURE));
        myMap.addMarker(mkTioCarlos);

        // Casa de mi tía Ana
        LatLng casaTiaAna = new LatLng(-17.7608, -63.1655);
        MarkerOptions mkTiaAna = new MarkerOptions()
                .position(casaTiaAna)
                .title("Casa de mi tía Ana")
                .snippet("Familia: 2do nivel")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_AZURE));
        myMap.addMarker(mkTiaAna);

        // ------- 3er nivel (VERDE) -------
        // Casa de mi primo Luis
        LatLng casaPrimoLuis = new LatLng(-17.7927, -63.2250);
        MarkerOptions mkPrimoLuis = new MarkerOptions()
                .position(casaPrimoLuis)
                .title("Casa de mi primo Luis")
                .snippet("Familia: 3er nivel")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_GREEN));
        myMap.addMarker(mkPrimoLuis);

        // Casa de mi prima Sofi
        LatLng casaPrimaSofi = new LatLng(-17.8120, -63.1558);
        MarkerOptions mkPrimaSofi = new MarkerOptions()
                .position(casaPrimaSofi)
                .title("Casa de mi prima Sofi")
                .snippet("Familia: 3er nivel")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_GREEN));
        myMap.addMarker(mkPrimaSofi);

        //  Al tocar un marker, mostrar su info y volcar la cámara a ese punto
        myMap.setOnMarkerClickListener(marker -> {
            marker.showInfoWindow();
            myMap.animateCamera(CameraUpdateFactory.newLatLngZoom(marker.getPosition(), 15f));
            return true; // consumimos el evento
        });


    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {
        super.onPointerCaptureChanged(hasCapture);
    }
}
