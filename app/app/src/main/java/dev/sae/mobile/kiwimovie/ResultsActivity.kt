package dev.sae.mobile.kiwimovie

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ImageButton
import android.widget.ListView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import dev.sae.mobile.kiwimovie.data.MovieDAO
import dev.sae.mobile.kiwimovie.data.Movies

class ResultsActivity : AppCompatActivity() {
    private lateinit var listView : ListView
    private lateinit var backBtn: ImageButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_result)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.result)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        listView = findViewById(R.id.resultListView)
        backBtn = findViewById(R.id.r_back)

        val adapter = ArrayAdapter(this,android.R.layout.simple_dropdown_item_1line,(intent.getParcelableExtra<Movies>("movies")!!.results))
        listView.adapter = adapter

        backBtn.setOnClickListener {
            finish()
        }
    }
}