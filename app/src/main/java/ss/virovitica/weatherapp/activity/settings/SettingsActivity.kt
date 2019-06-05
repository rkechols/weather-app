package ss.virovitica.weatherapp.activity.settings

import android.content.Context
import android.os.Bundle
import android.support.v7.app.AppCompatActivity
import android.text.Editable
import android.text.TextWatcher
import android.view.MenuItem
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.MapView
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.Marker
import com.google.android.gms.maps.model.MarkerOptions
import dagger.android.AndroidInjection
import kotlinx.android.synthetic.main.activity_settings.*
import kotlinx.android.synthetic.main.toolbar.*
import org.jetbrains.anko.*
import ss.virovitica.weatherapp.R
import ss.virovitica.weatherapp.activity.main.MainActivity
import javax.inject.Inject

class SettingsActivity: AppCompatActivity(), ISettingsView, OnMapReadyCallback {
    @Inject lateinit var presenter: ISettingsPresenter
    override val ctx: Context
        get() = this
    private var zipString = ""
    private var map: GoogleMap? = null
    private var marker: Marker? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        AndroidInjection.inject(this)
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        //set the zip code EditText
        cityCode.setText(presenter.zipCode.toString())
        cityCode.addTextChangedListener(object: TextWatcher{
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable) {
                zipString = s.toString()
                goButton.isEnabled = (zipString != "")
            }
        })
        //make the button do stuff
        goButton.setOnClickListener {
            presenter.zipCode = zipString.toLong()
            toast(R.string.zipCode_saved)
            startActivity(intentFor<MainActivity>().clearTop())
        }
        //load the map
        val map: MapView = findViewById(R.id.mapView)
        map.onCreate(null)
        map.onResume()
        map.getMapAsync(this)
    }

    override fun onDestroy() {
        presenter.unsubscribe()
        super.onDestroy()
    }

    override fun onOptionsItemSelected(item: MenuItem) = when (item.itemId) {
        android.R.id.home -> {
            onBackPressed()
            true
        }
        else -> false
    }

    override fun setZipText(zipCode: String) {
        zipString = zipCode
        cityCode.setText(zipCode)
        marker?.title = zipCode
        marker?.showInfoWindow()

    }

    override fun onMapReady(googleMap: GoogleMap?) {
        map = googleMap
        map?.setOnMapClickListener {
            marker?.remove()
            marker = map?.addMarker(MarkerOptions().position(LatLng(it.latitude, it.longitude)))
            presenter.reverseGeocode(it.latitude, it.longitude)
        }
    }
}