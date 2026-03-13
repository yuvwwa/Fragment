package com.example.fragment

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager

class MainActivity : AppCompatActivity() {

    lateinit var fm: FragmentManager
    lateinit var shortFragment: Fragment
    lateinit var detailFragment: Fragment

    lateinit var btnShort: Button
    lateinit var btnDetail: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        fm = supportFragmentManager

        shortFragment = ShortWeatherFragment()
        detailFragment = DetailWeatherFragment()

        fm.beginTransaction()
            .add(R.id.fragment_container, shortFragment)
            .commit()

        btnShort = findViewById(R.id.btnShort)
        btnDetail = findViewById(R.id.btnDetail)

        btnShort.setOnClickListener {
            fm.beginTransaction()
                .replace(R.id.fragment_container, shortFragment)
                .commit()
        }

        btnDetail.setOnClickListener {
            fm.beginTransaction()
                .replace(R.id.fragment_container, detailFragment)
                .commit()
        }
    }
}