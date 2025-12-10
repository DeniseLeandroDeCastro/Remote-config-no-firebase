package com.remoteconfignofirebase

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import com.google.firebase.Firebase
import com.google.firebase.remoteconfig.FirebaseRemoteConfig
import com.google.firebase.remoteconfig.remoteConfig
import com.google.firebase.remoteconfig.remoteConfigSettings
import com.remoteconfignofirebase.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var remoteConfig: FirebaseRemoteConfig

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        remoteConfig = Firebase.remoteConfig
        val configSettings = remoteConfigSettings {
            //minimumFetchIntervalInSeconds = 3600
            minimumFetchIntervalInSeconds = 0
        }
        remoteConfig.setConfigSettingsAsync(configSettings)

        remoteConfig.fetchAndActivate()
            .addOnCompleteListener(this) { task ->

                if (task.isSuccessful) {
                    Log.i("TESTE", "Sucesso")

                } else {
                    Log.i("TESTE", "Error: ${task.exception?.printStackTrace()}")
                }
                binding = ActivityMainBinding.inflate(layoutInflater)
                setContentView(binding.root)

                val showButtonFacebook = remoteConfig.getBoolean("show_button_facebook")
                binding.buttonLoginFacebook.isVisible = showButtonFacebook
            }
    }
}