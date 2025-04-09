package dev.sae.mobile.kiwimovie

import android.os.Bundle
import android.util.Log
import android.widget.ArrayAdapter
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import coil.load
import coil.transform.RoundedCornersTransformation
import dev.sae.mobile.kiwimovie.data.MovieDAO
import dev.sae.mobile.kiwimovie.data.MovieDetail
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MovieActivity : AppCompatActivity() {
    private val dao = MovieDAO.instance
    private lateinit var movie : MovieDetail
    private lateinit var backBtn: ImageButton
    private lateinit var title: TextView
    private lateinit var poster: ImageView
    private lateinit var overview: TextView
    private lateinit var date: TextView
    private lateinit var runtime: TextView
    private lateinit var budget: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_movie)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.movie)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        backBtn = findViewById(R.id.m_back)
        title = findViewById(R.id.m_title)
        poster = findViewById(R.id.m_iv)
        overview = findViewById(R.id.m_overview)
        date = findViewById(R.id.m_date)
        runtime = findViewById(R.id.m_runtime)
        budget = findViewById(R.id.m_budget)

        // Get the selected movie
        lifecycleScope.launch {
            try {
                movie = withContext(Dispatchers.IO) { dao.findMovie(intent.getIntExtra(MOVIE_ID, 0)).await() }
                title.text = movie.title
                poster.load(MovieDAO.IMAGE_PATH+movie.poster_path) {
                    crossfade(true)
                    transformations(RoundedCornersTransformation(15f))
                }
                overview.text = movie.overview
                date.text = movie.release_date
                runtime.text = "${movie.runtime} min"
                budget.text = "$${movie.budget}"
            } catch (e: Exception) {
                Log.e("MovieActivity", "Error parsing data ", e)
                Toast.makeText(this@MovieActivity, "Erreur : ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }

        backBtn.setOnClickListener {
            finish()
        }
    }

    companion object {
        val MOVIE_ID = "MOVIE_ID"
    }
}