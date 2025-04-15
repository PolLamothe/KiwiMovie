package dev.sae.mobile.kiwimovie

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import dev.sae.mobile.kiwimovie.data.Genre
import dev.sae.mobile.kiwimovie.data.MovieDAO
import dev.sae.mobile.kiwimovie.data.Person
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class SearchActivity: AppCompatActivity() {
    val dao = MovieDAO.instance
    private lateinit var genreField : AutoCompleteTextView
    private lateinit var searchButton : Button
    private lateinit var titleField : EditText
    private lateinit var realisateurField : AutoCompleteTextView
    private lateinit var anneeField : EditText
    private lateinit var genres : Genre
    private lateinit var backBtn : ImageButton
    private var realisateurs : List<Person>? = null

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
        searchButton = findViewById(R.id.search_button)
        titleField = findViewById(R.id.editTextText2)
        realisateurField = findViewById(R.id.realisateur)
        anneeField = findViewById(R.id.editTextDate2)
        backBtn = findViewById(R.id.s_back)

        lifecycleScope.launch {
            try {
                genres = withContext(Dispatchers.IO) { dao.findAllGenre().await() }
                val genresAdapter = ArrayAdapter(this@SearchActivity,android.R.layout.simple_dropdown_item_1line,genres.genres)
                genreField.setAdapter(genresAdapter)
            } catch (e: Exception) {
                Toast.makeText(this@SearchActivity, "Erreur : ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }

        realisateurField.addTextChangedListener(object : TextWatcher{
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {
            }

            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {
                lifecycleScope.launch {
                    try {
                        realisateurs = withContext(Dispatchers.IO) { (dao.searchPerson(realisateurField.text.toString()).await())
                            .results.filter { it -> it.known_for_department == "Directing" }}
                        val personsName = realisateurs!!.map{it -> it.name}
                        val personsAdapter = ArrayAdapter(this@SearchActivity,android.R.layout.simple_dropdown_item_1line,personsName)
                        realisateurField.setAdapter(personsAdapter)
                    } catch (e: Exception) {
                         println("Erreur : ${e.message}")
                    }
                }
            }

            override fun afterTextChanged(p0: Editable?) {
            }

        })

        searchButton.setOnClickListener{
            lifecycleScope.launch {
                try {
                    val annee = if (anneeField.text.toString().isBlank()) null else anneeField.text.toString().toInt()
                    val movies = dao.searchMovie(titleField.text.toString(),annee,
                        genres.genres.find{ it -> it.name == genreField.text.toString()}?.id
                    ,realisateurs?.find { it ->  it.name == realisateurField.text.toString()}?.id).await()
                    val intent = Intent(this@SearchActivity,ResultsActivity::class.java)
                    intent.putExtra("movies",movies)
                    startActivity(intent)
                } catch (e: Exception) {
                    println("Erreur : ${e.message}")
                }
            }
        }

        backBtn.setOnClickListener {
            finish()
        }
    }
}