package com.example.fragment

import android.os.Bundle
import android.view.*
import android.widget.TextView
import androidx.fragment.app.Fragment

class DetailWeatherFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        val view = inflater.inflate(R.layout.fragment_detail_weather, container, false)

        val weather = view.findViewById<TextView>(R.id.detailWeather)

        val temp = "18°C"
        val wind = "Ветер: 5 м/с"
        val humidity = "Влажность: 60%"

        weather.text = "Температура: $temp\n$wind\n$humidity"

        return view
    }
}