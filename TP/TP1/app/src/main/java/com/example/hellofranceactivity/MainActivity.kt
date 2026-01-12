package com.example.hellofranceactivity

import android.annotation.SuppressLint
import android.graphics.Color
import android.location.Location
import android.os.Bundle
import android.view.MotionEvent
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.math.*
import android.graphics.drawable.GradientDrawable
import android.view.View

class MainActivity : AppCompatActivity() {

    companion object {
        private const val LAT_MIN = 41.366036
        private const val LAT_MAX = 51.0898
        private const val LON_MIN = -5.143109
        private const val LON_MAX = 9.55316
    }

    private var gamesCount = 0
    private lateinit var topText: TextView
    private lateinit var image: ImageView
    private lateinit var quitButton: Button

    private var cities: List<City> = emptyList()
    private var currentCity: City? = null

    // Couleurs de fond selon la plage
    private val colors = arrayOf(
        Color.rgb(0, 0, 0),     // 1..10 : noir
        Color.rgb(0, 0, 255),   // 11..20 : bleu
        Color.rgb(255, 0, 0)    // 21+ : rouge
    )

    @SuppressLint("ClickableViewAccessibility")
    override fun onCreate(savedInstanceState: Bundle?) {
        val pinTap = findViewById<View>(R.id.pinTap)
        val pinCity = findViewById<View>(R.id.pinCity)

        makeCircle(pinTap, Color.RED)
        makeCircle(pinCity, Color.BLUE)

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val sys = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(sys.left, sys.top, sys.right, sys.bottom)
            insets
        }

        topText = findViewById(R.id.topText)
        image = findViewById(R.id.imageViewFrance)
        quitButton = findViewById(R.id.quitButton)

        // Style texte
        topText.setTextColor(Color.WHITE)

        cities = City.loadCities(this, R.raw.cities)
        if (cities.isEmpty()) {
            topText.text = getString(R.string.hello_world)
            Toast.makeText(this, "Aucune ville chargée (vérifie res/raw/cities.txt)", Toast.LENGTH_LONG).show()
            return
        }

        if (savedInstanceState != null) {
            gamesCount = savedInstanceState.getInt("gamesCount", 0)
            val savedName = savedInstanceState.getString("currentCityName", null)
            currentCity = cities.find { it.name == savedName } ?: cities.random()
        } else {
            currentCity = cities.random()
        }

        // Afficher la ville à trouver
        showPrompt()

        image.setOnTouchListener { v, event ->
            when (event.actionMasked) {
                MotionEvent.ACTION_DOWN -> {
                    handleMapTap(event.x, event.y)
                }
                else -> { /* ignore */ }
            }
            true
        }

        // Quit
        quitButton.setOnClickListener {
            Toast.makeText(this, getString(R.string.toast_quit), Toast.LENGTH_SHORT).show()
            finish()
        }

        // Appliquer la couleur de fond selon compteur existant
        applyTopTextBackground()
    }

    private fun showPrompt() {
        val name = currentCity?.name ?: "?"
        topText.text = "Trouve : $name"
    }

    @SuppressLint("SetTextI18n")
    private fun handleMapTap(x: Float, y: Float) {
        val drawable = image.drawable ?: return
        val imageCoords = image.touchToImageCoords(x, y) ?: return
        val imgX = imageCoords.first
        val imgY = imageCoords.second

        val (lat, lon) = imagePxToLatLon(imgX, imgY, drawable.intrinsicWidth, drawable.intrinsicHeight)

        val target = currentCity ?: return
        val results = FloatArray(1)
        Location.distanceBetween(
            lat, lon,
            target.latitude.toDouble(), target.longitude.toDouble(),
            results
        )
        val km = results[0] / 1000f

        gamesCount++
        applyTopTextBackground()

        val next = cities.random()
        currentCity = if (next.name == target.name && cities.size >= 2)
            cities.filter { it.name != target.name }.random()
        else next

        topText.text = "Distance: %.1f km | Parties: %d\nProchaine: %s".format(km, gamesCount, currentCity!!.name)
        
    }

    private fun applyTopTextBackground() {
        val color = when (gamesCount) {
            in 1..10 -> colors[0]
            in 11..20 -> colors[1]
            else -> colors[2]
        }
        topText.setBackgroundColor(color)
    }


    private fun latToMercatorY(latDeg: Double): Double {
        val phi = Math.toRadians(latDeg)
        return ln(tan(Math.PI / 4 + phi / 2))
    }

    private fun mercatorYToLat(y: Double): Double {
        return Math.toDegrees(2 * atan(exp(y)) - Math.PI / 2)
    }

    private fun imagePxToLatLon(imgX: Float, imgY: Float, imgW: Int, imgH: Int): Pair<Double, Double> {
        val nx = imgX / imgW.toFloat()
        val ny = imgY / imgH.toFloat()

        val lon = LON_MIN + nx * (LON_MAX - LON_MIN)

        val yTop = latToMercatorY(LAT_MAX)
        val yBottom = latToMercatorY(LAT_MIN)
        val yMerc = yTop + ny * (yBottom - yTop)
        val lat = mercatorYToLat(yMerc)

        return lat to lon
    }

    private fun ImageView.touchToImageCoords(x: Float, y: Float): Pair<Float, Float>? {
        val d = drawable ?: return null
        val inverse = android.graphics.Matrix()
        if (!imageMatrix.invert(inverse)) return null
        val pts = floatArrayOf(x, y)
        inverse.mapPoints(pts)
        if (pts[0] < 0f || pts[1] < 0f || pts[0] > d.intrinsicWidth || pts[1] > d.intrinsicHeight) {
            return null
        }
        return pts[0] to pts[1]
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt("gamesCount", gamesCount)
        outState.putString("currentCityName", currentCity?.name)
    }
    private fun makeCircle(view: View, color: Int) {
        val d = GradientDrawable().apply {
            shape = GradientDrawable.OVAL
            setColor(color)
        }
        view.background = d
    }

    private fun ImageView.imageToViewCoords(imgX: Float, imgY: Float): Pair<Float, Float>? {
        val m = imageMatrix ?: return null
        val pts = floatArrayOf(imgX, imgY)
        m.mapPoints(pts) // maintenant en coords de l'ImageView (donc du FrameLayout)
        return pts[0] to pts[1]
    }

    private fun placePin(pin: View, vx: Float, vy: Float) {
        // centre la View sur le point (par défaut x/y positionnent le coin haut-gauche)
        val halfW = pin.width / 2f
        val halfH = pin.height / 2f
        pin.x = vx - halfW
        pin.y = vy - halfH
        pin.visibility = View.VISIBLE
    }

    private fun latLonToImagePx(lat: Double, lon: Double, imgW: Int, imgH: Int): Pair<Float, Float> {
        val nx = ((lon - LON_MIN) / (LON_MAX - LON_MIN)).coerceIn(0.0, 1.0)
        val yTop = latToMercatorY(LAT_MAX)
        val yBottom = latToMercatorY(LAT_MIN)
        val yMerc = latToMercatorY(lat)
        val ny = ((yMerc - yTop) / (yBottom - yTop)).coerceIn(0.0, 1.0)
        val imgX = (nx * imgW).toFloat()
        val imgY = (ny * imgH).toFloat()
        return imgX to imgY
    }

}
