package dev.sae.mobile.kiwimovie

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class SearchActivity: AppCompatActivity() {
    val dao = MovieDAO()
    private lateinit var genreField : AutoCompleteTextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_search)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.search)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        genreField = findViewById(R.id.autoCompleteTextView)
        lifecycleScope.launch {
            try {
                val genres = withContext(Dispatchers.IO) { dao.findAllGenre().await() }
                val genresName = genres.genres.map{it -> it.name}
                val genresAdapter = ArrayAdapter(this@SearchActivity,android.R.layout.simple_dropdown_item_1line,genresName)
                genreField.setAdapter(genresAdapter)
            } catch (e: Exception) {
                Toast.makeText(this@SearchActivity, "Erreur : ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }
}