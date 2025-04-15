package dev.sae.mobile.kiwimovie

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.ImageButton
import android.widget.ListView
import android.widget.Spinner
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import dev.sae.mobile.kiwimovie.data.MovieDAO
import dev.sae.mobile.kiwimovie.data.Movies

class ResultsActivity : AppCompatActivity() {
    private lateinit var listView : ListView
    private lateinit var backBtn: ImageButton
    private lateinit var sortSpinner : Spinner

    private val sortOption = listOf<String> ("Année decroissant","Année croissant","Popularité")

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
        sortSpinner = findViewById(R.id.spinner)

        val spinnerAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, sortOption)
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        sortSpinner.adapter = spinnerAdapter


        var movieList = intent.getParcelableExtra<Movies>("movies")!!.results


        val adapter = ArrayAdapter(this,android.R.layout.simple_dropdown_item_1line,movieList)
        listView.adapter = adapter

        sortSpinner.setOnItemSelectedListener(object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View, position: Int, id: Long) {
                val selectedOption = sortOption[position]
                if(selectedOption == "Année croissant"){
                    movieList = movieList.sortedBy { it -> it.getYear() }
                    adapter.clear()
                    adapter.addAll(movieList)
                    adapter.notifyDataSetChanged()
                }else if(selectedOption == "Année decroissant"){
                    movieList = movieList.sortedBy { it -> it.getYear() }.reversed()
                    adapter.clear()
                    adapter.addAll(movieList)
                    adapter.notifyDataSetChanged()
                }else if(selectedOption == "Popularité"){
                    movieList = movieList.sortedBy { it -> it.popularity }
                    adapter.clear()
                    adapter.addAll(movieList)
                    adapter.notifyDataSetChanged()
                }
            }

            override fun onNothingSelected(parent: AdapterView<*>) {
                // Optionnel
            }
        })

        listView.setOnItemClickListener { parent, view, position, id ->
            val intent = Intent(this, MovieActivity::class.java).apply {
                putExtra(MovieActivity.MOVIE_ID, movieList[position].id)
            }
            startActivity(intent)
        }
        backBtn.setOnClickListener {
            finish()
        }
    }
}