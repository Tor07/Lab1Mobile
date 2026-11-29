package com.tor07.lab1mobile

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val emailText = findViewById<TextView>(R.id.emailText)
        val contactButton = findViewById<Button>(R.id.contactButton)

        emailText.setOnClickListener {
            openEmail()
        }

        contactButton.setOnClickListener {
            openEmail()
        }
    }

    private fun openEmail() {
        val email = getString(R.string.email_address)

        val intent = Intent(Intent.ACTION_SENDTO).apply {
            data = Uri.parse("mailto:$email")
        }

        try {
            startActivity(intent)
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(
                this,
                R.string.email_app_not_found,
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
