package com.example.navigationtypes

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        if (savedInstanceState == null) {

            supportFragmentManager.beginTransaction()
                .replace(
                    R.id.container,
                    HomeFragment(),
                    "home"
                )
                .commit()
        }

        val home = supportFragmentManager.findFragmentByTag("home")

        Log.d("FRAGMENT MAIN", home.toString())
    }
}