package com.example.contactapp

import android.content.Context
import android.content.SharedPreferences

class PrefManager private constructor(context: Context) {

    // buat bariable singleton

    private val sharedPreferences: SharedPreferences

    companion object {
        // key yg digunakan untuk reference menyimpan dan megambil data
        private const val PREF_FILENAME = "AuthAppPref"
        private const val KEY_IS_LOGGED_IN = "isLoggedIn"
        private const val KEY_USERNAME = "username"
        private const val KEY_PASSWORD = "password"

        @Volatile
        private var instance: PrefManager? = null

        fun getInstance(context: Context): PrefManager {
            return instance ?: synchronized(this) {
                instance ?: PrefManager(context.applicationContext).also {
                    instance = it
                }
            }
        }
    }

    init {
        sharedPreferences = context.getSharedPreferences(PREF_FILENAME, Context.MODE_PRIVATE)
    }

    // fungsi utnk simapn flag apaka user udah login ato blm,
    // type booleam
    fun setLoggedIn(isLoggedIn: Boolean) {
        val editor = sharedPreferences.edit()
        editor.putBoolean(KEY_IS_LOGGED_IN, isLoggedIn)

        editor.apply()
    }

    // fungsi cek user udah login atau belum
    fun isLoggedIn(): Boolean {
        return sharedPreferences.getBoolean(KEY_IS_LOGGED_IN, false)
    }

    fun saveUsername(username: String) {
        val editor = sharedPreferences.edit()

        //simpan data usernmae
        editor.putString(KEY_USERNAME, username)

        editor.apply()
    }

    // fungsi simpan password
    // hanya untuk studi kasus
    // di production tidak boelh save pw do sharedPreferende

    fun savePassword(password: String) {
        val editor = sharedPreferences.edit()

        editor.putString(KEY_PASSWORD, password)

        editor.apply()
    }

    // fungsi get uname
    fun getUsername(): String {
        return sharedPreferences.getString(KEY_USERNAME, "") ?: ""
    }
    fun getPassword(): String {
        return sharedPreferences.getString(KEY_PASSWORD, "") ?: ""
    }
}