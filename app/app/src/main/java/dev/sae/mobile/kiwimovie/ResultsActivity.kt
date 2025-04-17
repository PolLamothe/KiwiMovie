package dev.sae.mobile.kiwimovie

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.ListView
import android.widget.Spinner
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import coil.load
import coil.transform.RoundedCornersTransformation
import dev.sae.mobile.kiwimovie.data.Movie
import dev.sae.mobile.kiwimovie.data.MovieDAO
import dev.sae.mobile.kiwimovie.data.Movies
import java.util.Locale

class ResultsActivity : AppCompatActivity() {
    private lateinit var listView : ListView
    private lateinit var backBtn: ImageButton
    private lateinit var sortSpinner : Spinner

    val locale = Locale.getDefault()

    private val sortOption = if (locale.language == "en") {
        listOf<String> ("Popularity","Year descending","Year ascending ")
    } else {
        listOf<String> ("Popularité","Année decroissant","Année croissant")
    }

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


        val adapter = MovieAdapter(this, movieList)
        listView.adapter = adapter

        sortSpinner.setOnItemSelectedListener(object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View, position: Int, id: Long) {
                val selectedOption = sortOption[position]
                if(selectedOption == sortOption[2]){
                    movieList = movieList.sortedBy { it -> it.getYear() }
                    adapter.clear()
                    adapter.addAll(movieList)
                    adapter.notifyDataSetChanged()
                }else if(selectedOption == sortOption[1]){
                    movieList = movieList.sortedBy { it -> it.getYear() }.reversed()
                    adapter.clear()
                    adapter.addAll(movieList)
                    adapter.notifyDataSetChanged()
                }else if(selectedOption == sortOption[0]){
                    movieList = movieList.sortedBy { it -> it.popularity }.reversed()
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

class MovieAdapter(context: Context, private val movies: List<Movie>) : ArrayAdapter<Movie>(context, 0, movies) {
    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context).inflate(R.layout.movie_list_item, parent, false)

        val movie = movies[position]
        val imageView = view.findViewById<ImageView>(R.id.movieImage)
        val titleView = view.findViewById<TextView>(R.id.movieTitle)

        imageView.load(MovieDAO.IMAGE_PATH+movie.poster_path) {
            crossfade(true)
            transformations(RoundedCornersTransformation(15f))
        }

        titleView.text = "${movie.title} (${movie.release_date.split("-")[0]})"

        return view
    }
}