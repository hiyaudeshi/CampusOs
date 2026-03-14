package com.campusos.app

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.campusos.app.databinding.ActivityMainBinding
import com.campusos.app.ui.attendance.AttendanceFragment
import com.campusos.app.ui.calendar.CalendarFragment
import com.campusos.app.ui.canteen.CanteenFragment
import com.campusos.app.ui.dashboard.DashboardFragment
import com.campusos.app.ui.planner.PlannerFragment

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Load dashboard by default
        loadFragment(DashboardFragment())

        // Bottom Navigation
        binding.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home       -> loadFragment(DashboardFragment())
                R.id.nav_attendance -> loadFragment(AttendanceFragment())
                R.id.nav_canteen    -> loadFragment(CanteenFragment())
                R.id.nav_planner    -> loadFragment(PlannerFragment())
                R.id.nav_calendar   -> loadFragment(CalendarFragment())
            }
            true
        }

        // Navigation Drawer
        binding.navView.setNavigationItemSelectedListener { item ->
            binding.drawerLayout.closeDrawers()
            when (item.itemId) {
                R.id.nav_profile -> {
                    startActivity(
                        android.content.Intent(this, PhotoFrameActivity::class.java)
                    )
                }
                R.id.nav_college_website -> {
                    startActivity(
                        android.content.Intent(this, WebViewActivity::class.java)
                    )
                }
                R.id.nav_database -> {
                    startActivity(
                        android.content.Intent(this, DatabaseDemoActivity::class.java)
                    )
                }
                R.id.nav_about -> {
                    androidx.appcompat.app.AlertDialog.Builder(this)
                        .setTitle("About CampusOS")
                        .setMessage(
                            "CampusOS v1.0\n\n" +
                                    "A smart student companion app built with:\n" +
                                    "• Kotlin + Android Studio\n" +
                                    "• View Binding\n" +
                                    "• SQLite Database\n" +
                                    "• Fragments + Navigation\n" +
                                    "• RecyclerView + ListView\n\n" +
                                    "Built for MAD Lab — 2024"
                        )
                        .setPositiveButton("OK", null)
                        .show()
                }
            }
            true
        }
    }

    fun openDrawer() {
        binding.drawerLayout.openDrawer(
            androidx.core.view.GravityCompat.START
        )
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}