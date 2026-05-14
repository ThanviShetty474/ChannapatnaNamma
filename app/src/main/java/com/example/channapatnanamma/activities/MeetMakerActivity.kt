package com.example.channapatnanamma.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.channapatnanamma.R
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions

class MeetMakerActivity : AppCompatActivity(), OnMapReadyCallback {

    private lateinit var mMap: GoogleMap

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_meet_maker)

        val mapFragment = supportFragmentManager
            .findFragmentById(R.id.map) as SupportMapFragment

        mapFragment.getMapAsync(this)
    }

    override fun onMapReady(googleMap: GoogleMap) {

        mMap = googleMap

        mMap.mapType = GoogleMap.MAP_TYPE_NORMAL

        val workshop1 = LatLng(12.6516, 77.2067)
        val workshop2 = LatLng(12.6525, 77.2078)
        val workshop3 = LatLng(12.6534, 77.2089)
        val workshop4 = LatLng(12.6542, 77.2056)
        val workshop5 = LatLng(12.6550, 77.2095)

        mMap.addMarker(
            MarkerOptions()
                .position(workshop1)
                .title("Ramesh Toys Workshop")
        )

        mMap.addMarker(
            MarkerOptions()
                .position(workshop2)
                .title("Lakshmi Crafts")
        )

        mMap.addMarker(
            MarkerOptions()
                .position(workshop3)
                .title("Heritage Wood Arts")
        )

        mMap.addMarker(
            MarkerOptions()
                .position(workshop4)
                .title("Traditional Lac Studio")
        )

        mMap.addMarker(
            MarkerOptions()
                .position(workshop5)
                .title("Channapatna Toy Makers")
        )

        mMap.animateCamera(
            CameraUpdateFactory.newLatLngZoom(workshop1, 15f)
        )
    }
}
