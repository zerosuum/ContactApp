package com.example.contactapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.contactapp.databinding.ActivityMainBinding
import com.example.contactapp.PrefManager
import android.content.Intent

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var prefManager: PrefManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater);

        // assign pref
        prefManager = PrefManager.getInstance(this)

        checkLoginStatus()

        setContentView(binding.root)

        with(binding) {
            txtUsername.text = prefManager.getUsername()
        }
    }

    fun checkLoginStatus() {
        //cek di pref manager dah login ato blm
        val isLoggedIn = prefManager.isLoggedIn()

        if (!isLoggedIn) {
            var intent = Intent(this@MainActivity, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}