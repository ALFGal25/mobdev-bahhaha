package com.example.medremind.profile

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.medremind.R
import com.example.medremind.login.LoginActivity

class ProfileActivity : AppCompatActivity(), ProfileContract.View {

    private lateinit var tvUserName: TextView
    private lateinit var tvUserEmail: TextView
    private lateinit var tvCaregiver: TextView
    private lateinit var btnLogout: Button
    private lateinit var tvBack: TextView

    private lateinit var presenter: ProfilePresenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.profile_activity)

        tvUserName = findViewById(R.id.tvUserName)
        tvUserEmail = findViewById(R.id.tvUserEmail)
        tvCaregiver = findViewById(R.id.tvCaregiver)
        btnLogout = findViewById(R.id.btnLogout)
        tvBack = findViewById(R.id.tvBack)

        val model = ProfileModel(this)
        presenter = ProfilePresenter(this, model)

        btnLogout.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Log Out")
                .setMessage("Are you sure you want to log out?")
                .setPositiveButton("Log Out") { _, _ -> presenter.onLogoutClicked() }
                .setNegativeButton("Cancel", null)
                .show()
        }

        tvBack.setOnClickListener { finish() }

        presenter.loadProfile()
    }

    override fun showUserName(name: String) {
        tvUserName.text = name
    }

    override fun showUserEmail(email: String) {
        tvUserEmail.text = email
    }

    override fun showCaregiver(name: String) {
        tvCaregiver.text = "Linked Caregiver: $name"
    }

    override fun navigateToLogin() {
        val intent = Intent(this, LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }

    override fun showMessage(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    override fun onDestroy() {
        super.onDestroy()
        presenter.onDestroy()
    }
}