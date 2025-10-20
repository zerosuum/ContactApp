package com.example.contactapp

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.contactapp.databinding.ActivityRegisterBinding

class RegisterActivity : AppCompatActivity() {

    private  lateinit var binding: ActivityRegisterBinding
    private lateinit var prefManager: PrefManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityRegisterBinding.inflate(layoutInflater)

        prefManager = PrefManager.getInstance(this)

        setContentView(binding.root)

        with(binding) {

            // handle ketika user klik regist

            btnRegister.setOnClickListener {
                // ambil data dr form
                val username = edtUsername.text.toString()
                val password = edtPassword.text.toString()
                val confirmPassword = edtPasswordConfirm.text.toString()

                // handle kalo unam e/ pw kosong
                if (username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                    Toast.makeText(
                        this@RegisterActivity,
                        "Semua field harus diisi.",
                        Toast.LENGTH_SHORT
                    ).show()
                } else if (password != confirmPassword) {
                    Toast.makeText(
                        this@RegisterActivity,
                        "Password dan confirm password tidak sesuai.",
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    // jika semua persyaratan regist sesuai
                    // simpan dat ake sharedpreference

                    prefManager.saveUsername(username)
                    prefManager.savePassword(password)
                    prefManager.setLoggedIn(true)
                }
            }

        }
    }

    fun checkLoginStatus() {
        var isLoggedIn = prefManager.isLoggedIn()
        if (isLoggedIn) {
            Toast.makeText(
                this@RegisterActivity,
                "Register berhasil yey",
                Toast.LENGTH_SHORT
            ).show()
        } else {
            Toast.makeText(
                this@RegisterActivity,
                "Register gagal",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}