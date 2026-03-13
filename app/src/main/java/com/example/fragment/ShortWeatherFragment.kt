package com.example.fragment

import android.os.Bundle
import android.view.*
import android.widget.TextView
import androidx.fragment.app.Fragment

class ShortWeatherFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        val view = inflater.inflate(R.layout.fragment_short_weather, container, false)

        val weather = view.findViewById<TextView>(R.id.shortWeather)

        val temperature = "18°C"
        val icon = "☀\uFE0F"

        weather.text = "$icon  $temperature"

        return view
    }
}