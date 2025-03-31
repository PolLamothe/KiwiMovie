package dev.sae.mobile.kiwimovie

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.activity.contextaware.withContextAvailable
import com.google.android.material.tabs.TabLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.tabs.TabLayoutMediator
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json

class MainActivity : AppCompatActivity() {
    private lateinit var btnSearch: FloatingActionButton
    private lateinit var tabs : TabLayout
    private lateinit var viewPager: ViewPager2
    private val dao = MovieDAO()
    //private lateinit var homeFetchJob : Job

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
        val tvTest = findViewById<TextView>(R.id.main_tv_test)

        // Associate viewPager with tabs
        viewPager.isUserInputEnabled = false
        val homeViewPagerAdapter = HomeViewPagerAdapter(this)
        viewPager.adapter = homeViewPagerAdapter
        TabLayoutMediator(tabs, viewPager) { tab, position ->
            tab.text = homeViewPagerAdapter.titres[position]
        }.attach()

        // Start fetch for tabs
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val res = dao.findNowPlaying().await()
                withContext(Dispatchers.Main) {
                    // TODO : Mettre dans le bon onglet
                    val title = findViewById<TextView>(R.id.lm_tv)
                    title.text = "${res.results[0].title} :\n${res.results[0].overview}"
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(this@MainActivity, "Erreur : ${e.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }

        // Listener
        btnSearch.setOnClickListener {
            val i = Intent(this, SearchActivity::class.java)
            startActivity(i)
        }

    }
}