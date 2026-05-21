package com.example.medremind.dashboard

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.medremind.R
import com.example.medremind.model.Medication
import com.example.medremind.profile.ProfileActivity

class DashboardActivity : AppCompatActivity(), DashboardContract.View {

    private lateinit var tvWelcome: TextView
    private lateinit var rvUpcoming: RecyclerView
    private lateinit var rvMissed: RecyclerView
    private lateinit var tvProfileLink: TextView

    private lateinit var upcomingAdapter: MedicationAdapter
    private lateinit var missedAdapter: MedicationAdapter
    private lateinit var presenter: DashboardPresenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.dashboard_activity)

        tvWelcome = findViewById(R.id.tvWelcome)
        rvUpcoming = findViewById(R.id.rvUpcoming)
        rvMissed = findViewById(R.id.rvMissed)
        tvProfileLink = findViewById(R.id.tvProfileLink)

        upcomingAdapter = MedicationAdapter(emptyList()) { id -> presenter.onMarkTaken(id) }
        missedAdapter = MedicationAdapter(emptyList())

        rvUpcoming.layoutManager = LinearLayoutManager(this)
        rvUpcoming.adapter = upcomingAdapter

        rvMissed.layoutManager = LinearLayoutManager(this)
        rvMissed.adapter = missedAdapter

        val model = DashboardModel(this)
        presenter = DashboardPresenter(this, model)

        tvProfileLink.setOnClickListener { presenter.onProfileClicked() }

        presenter.loadDashboard()
    }

    override fun showUserName(name: String) {
        tvWelcome.text = "Hello, $name 👋"
    }

    override fun showUpcomingMedications(medications: List<Medication>) {
        upcomingAdapter.updateData(medications)
    }

    override fun showMissedAlerts(medications: List<Medication>) {
        missedAdapter.updateData(medications)
    }

    override fun navigateToProfile() {
        startActivity(Intent(this, ProfileActivity::class.java))
    }

    override fun showMessage(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    override fun onDestroy() {
        super.onDestroy()
        presenter.onDestroy()
    }
}