package dev.sae.mobile.kiwimovie

import android.content.Intent
import android.os.Bundle
import com.google.android.material.tabs.TabLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.tabs.TabLayoutMediator
import dev.sae.mobile.kiwimovie.adapters.HomeViewPagerAdapter
import dev.sae.mobile.kiwimovie.data.MovieDAO

class MainActivity : AppCompatActivity() {
    private lateinit var btnSearch: FloatingActionButton
    private lateinit var tabs : TabLayout
    private lateinit var viewPager: ViewPager2

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Find elements
        btnSearch = findViewById(R.id.btn_search)
        tabs = findViewById(R.id.main_tabs)
        viewPager = findViewById(R.id.main_view_pager)

        // Associate viewPager with tabs
        viewPager.isUserInputEnabled = false
        val homeViewPagerAdapter = HomeViewPagerAdapter(this)
        viewPager.adapter = homeViewPagerAdapter
        TabLayoutMediator(tabs, viewPager) { tab, position ->
            tab.text = homeViewPagerAdapter.titres[position]
        }.attach()

        // Listener
        btnSearch.setOnClickListener {
            val i = Intent(this, SearchActivity::class.java)
            startActivity(i)
        }

    }
}